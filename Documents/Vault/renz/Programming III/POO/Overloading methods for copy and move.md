zIt's just applying `const&` and `&&` overloads to regular methods, same as the constructors.

### Simple example

```cpp
class Playlist {
    std::vector<std::string> songs;

public:
    // accepts an lvalue — COPIES the song in
    void addSong(const std::string& song) {
        songs.push_back(song);  // copy
    }

    // accepts an rvalue — MOVES the song in
    void addSong(std::string&& song) {
        songs.push_back(std::move(song));  // move the rvalue -> lvalue
    }
};
```

Usage:

```cpp
Playlist p;

std::string s = "Bohemian Rhapsody";
p.addSong(s);                // calls const& overload — s is an lvalue, gets copied
p.addSong("Stairway to Heaven"); // calls && overload — temporary, gets moved
p.addSong(std::move(s));     // calls && overload — explicitly moved
```

---

### But there's a cleaner modern approach — take by value
Writing two overloads every time gets tedious. A common modern pattern is to just **take by value and move in**:

```cpp
class Playlist {
    std::vector<std::string> songs;

public:
    void addSong(std::string song) {  // takes by value
        songs.push_back(std::move(song));
    }
};
```

What happens now:

```cpp
std::string s = "Bohemian Rhapsody";
p.addSong(s);                    // s is copied INTO the parameter, then moved into songs
p.addSong("Stairway to Heaven"); // temporary is moved INTO the parameter, then moved into songs
p.addSong(std::move(s));         // s is moved INTO the parameter, then moved into songs
```

One function handles both cases. The copy or move happens at the **call site** when binding to the parameter, not inside the function.

---

**When to use which approach:**

| Approach                          | Use when                                                    |
| --------------------------------- | ----------------------------------------------------------- |
| Two overloads (`const&` and `&&`) | Performance-critical code, the type is expensive to copy    |
| Take by value                     | Cleaner code, the type is cheap or you're storing it anyway |

---

So the full picture is:

|Call|Cost|
|---|---|
|`addSong(s)` lvalue|1 copy + 1 move|
|`addSong(std::move(s))` rvalue|1 move + 1 move|

Compare that to the two-overload approach:

|Call|Cost|
|---|---|
|`addSong(s)` lvalue|1 copy|
|`addSong(std::move(s))` rvalue|1 move|