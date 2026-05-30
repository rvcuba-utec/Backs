## TCP/IP

### The Problem First

By the mid-1970s, ARPANET existed, but a new problem emerged. People started building **other networks** too:

- **SATNET** — a satellite-based network
- **PRNET** — a packet radio network
- Various university and military networks

Each network worked fine **on its own**, but they couldn't talk to each other. It was like everyone speaking different languages — a computer on ARPANET had no idea how to communicate with one on SATNET. There was no common rulebook.

This is what **Vint Cerf** and **Bob Kahn** set out to solve in 1974. They're often called the **"Fathers of the Internet"** because of it.

---

### What Is a Protocol?

Before diving in — a **protocol** is just an agreed set of rules for communication. Humans have protocols too: when you make a phone call, you both say "hello," take turns speaking, and say "goodbye" at the end. Everyone follows the same script so the conversation works.

TCP/IP is simply the agreed protocol (rulebook) that **all computers on the internet follow**, regardless of what hardware or software they run.

---

### TCP/IP is Actually Two Protocols

The name combines two separate but complementary tools:

---

#### 1. IP — Internet Protocol

**IP's job: Addressing and routing**

IP gave every device on the network a unique address — an **IP address** (like `192.168.1.1`). Think of it as a **postal address** for your computer.

When you send data, IP:

- Stamps each packet with the **sender's address** and **destination address**
- Lets routers along the way read the destination and decide which direction to forward the packet
- Gets the packet from point A to point B

However, IP alone is "dumb" — it just throws packets out there with no guarantee they arrive, arrive in order, or arrive at all. That's where TCP comes in.

---

#### 2. TCP — Transmission Control Protocol

**TCP's job: Reliability and reassembly**

TCP is the responsible one. It ensures that data arrives **completely, correctly, and in order**. It works like a conversation with confirmation:

1. **Handshake first** — before sending anything, TCP does a "three-way handshake":
    - Sender says: _"SYN"_ (I want to connect)
    - Receiver replies: _"SYN-ACK"_ (Got it, go ahead)
    - Sender confirms: _"ACK"_ (Starting now)
2. **Sends packets** — breaks data into numbered packets and sends them
3. **Waits for acknowledgment** — the receiver sends back an **"ACK"** (acknowledgment) for every packet received
4. **Resends if needed** — if no ACK comes back in time, TCP automatically resends that packet
5. **Reassembles in order** — puts all packets back in the right sequence at the destination

---

### A Simple Analogy

Imagine you're sending a 10-page document to a friend by mail:

|Step|IP's role|TCP's role|
|---|---|---|
|Splitting|Tears doc into 10 pages|Numbers each page 1–10|
|Addressing|Writes your address + friend's address on each envelope|Notes which page is inside|
|Sending|Drops all envelopes in the mailbox|—|
|Tracking|—|Waits for friend to confirm each page arrived|
|Problems|—|Re-sends any page that got lost|
|Receiving|Friend gets envelopes|Friend sorts pages 1–10 and reads the full doc|

**IP moves the data. TCP makes sure it gets there properly.**

---

### Why Was This So Revolutionary?

Before TCP/IP, if you wanted two different networks to communicate, someone had to manually build a custom bridge between them — expensive and fragile.

TCP/IP introduced the concept of an **"inter-network"** (which is literally where the word **"internet"** comes from). Any network, anywhere, built by anyone, could join — as long as it agreed to speak TCP/IP.

It was like agreeing that **all countries would use the same electrical outlet standard**. Suddenly everything just... connects.

---

### The Layers — How It Fits Together

TCP/IP is part of a **layered system**. Think of it like sending a package through a courier:

```
[ Application Layer ]  →  Your actual data (a webpage, an email, a video)
        ↓
[  TCP Layer  ]        →  Breaks into packets, ensures delivery
        ↓
[   IP Layer  ]        →  Addresses and routes each packet
        ↓
[ Physical Layer ]     →  The actual cable or wireless signal carrying the bits
```

Each layer only talks to the one above and below it — they don't need to know how the others work internally. This **modularity** is why the internet scales so well.

---

### January 1, 1983 — "Flag Day"

On this date, ARPANET **forced every connected computer to switch to TCP/IP** — no more old protocols. This is considered by many historians as the **actual birth of the internet** as we know it, because for the first time there was one universal language tying everything together.

Vint Cerf later joked it was like **"getting everyone to agree to drive on the same side of the road."**

---

### TCP/IP Today

It still runs **everything** — every website you visit, every message you send, every video you stream all uses TCP/IP at its core. Over 50 years later, the fundamental design Cerf and Kahn sketched out in 1974 is still the backbone of the modern internet. It's one of the most enduring and impactful engineering decisions in history.


## The World Wide Web — The Internet You Can _See_

### First, a Crucial Distinction

This trips up almost everyone:

> **The Internet ≠ The World Wide Web**

- The **Internet** = the physical infrastructure (cables, routers, TCP/IP) — the _roads and highways_
- The **World Wide Web** = a service that _runs on top_ of the internet — the _cars and destinations_ traveling those roads

The internet existed for ~20 years before the Web. Scientists were using it to send emails and transfer files, but it was purely **text-based, command-line, and extremely technical**. Normal people had no way to use it.

That's the problem Tim Berners-Lee solved.

---

### The Man Behind It — Tim Berners-Lee

In 1989, a British scientist working at **CERN** (the particle physics lab in Switzerland) wrote a proposal to his boss titled **"Information Management: A Proposal."**

His boss famously wrote on it: _"Vague but exciting."_

That vague idea became the World Wide Web.

Berners-Lee wasn't trying to change the world — he had a very specific, practical problem. CERN had **thousands of researchers** constantly coming and going, each with their own computers and documents. There was no good way to share or link information between them. Every time someone left, their knowledge was essentially lost.

His idea: what if documents could **link to other documents**, stored on any computer, anywhere?

---

### The Three Inventions

Berners-Lee built the Web on three core inventions that all still exist today:

---

#### 1. HTML — HyperText Markup Language

**The language of web pages**

HTML is the code used to _write_ a webpage. It tells the browser:

- This is a **heading**
- This is a **paragraph**
- This is an **image**
- This is a **hyperlink** — and clicking it takes you _somewhere else_

That last part — the **hyperlink** — was the game changer. For the first time, documents could reference and connect to other documents instantly. You didn't search for something, you just _clicked_ your way through connected information.

This is the "HyperText" in HTML — text that links to other text.

---

#### 2. HTTP — HyperText Transfer Protocol

**The rules for requesting and delivering web pages**

Remember how TCP/IP is the universal language for moving data? HTTP is built _on top_ of that, specifically for the Web. It's the protocol that governs how:

- Your browser **requests** a page: _"Hey server, give me this webpage"_
- The server **responds**: _"Here it is"_

Every time you click a link, your browser sends an HTTP request. It happens in milliseconds. You see `https://` at the start of every web address — that's HTTP (the S stands for Secure, an encrypted version added later).

---

#### 3. URLs — Uniform Resource Locators

**The address system for the Web**

A URL is simply the **address of a webpage**, like:

```
https://www.cern.ch/about/history
  │        │           │
  │        │           └── The specific page
  │        └────────────── The website (domain)
  └─────────────────────── The protocol (HTTP)
```

Just like IP addresses gave computers unique addresses on the internet, URLs gave **every webpage** a unique, findable address anywhere in the world.

---

### How It All Works Together — A Single Click

When you click a link, here's what happens in under a second:

```
1. You click a URL
        ↓
2. Your browser sends an HTTP request
   ("GET me this page")
        ↓
3. TCP/IP carries that request across
   the internet to the right server
        ↓
4. The server finds the HTML file
   and sends it back
        ↓
5. TCP/IP delivers it to your browser
        ↓
6. Your browser reads the HTML and
   renders it as a visual page
        ↓
7. You see the webpage ✓
```

Every layer we've discussed — cables, TCP/IP, DNS — is silently doing its job underneath, and the Web sits on top making it all human-friendly.

---

### August 6, 1991 — The First Website

Berners-Lee published the **world's first website** on this date, hosted on his own computer at CERN. It was a plain text page explaining what the World Wide Web was and how to use it.

You can still visit it today at **info.cern.ch** — it looks exactly as boring as you'd expect from 1991. 😄

---

### The Web Goes Public — Mosaic (1993)

For a couple of years, the Web was still mostly used by scientists. The real explosion came in **1993** when a team at the University of Illinois released **Mosaic** — the first browser that could display:

- **Images** inline with text (before this, images were separate)
- A simple, clickable **graphical interface**
- Available for regular home computers

Suddenly the Web wasn't just for physicists. Anyone could use it. Within a year, web traffic grew by **341,000%**.

---

### What the Web Added Over Raw Internet

|Feature|Before Web|After Web|
|---|---|---|
|Navigation|Command-line typing|Point and click|
|Documents|Separate, isolated files|Linked, interconnected pages|
|Media|Text only|Text, images, video, audio|
|Access|Experts only|Anyone|
|Discovery|You had to know exact addresses|Browsing and linking|

---

### The Web vs. Other Internet Services

The Web is actually just _one_ of many services running on the internet. Others include:

- **Email** — uses its own protocols (SMTP, IMAP), not HTTP
- **FTP** — file transfer, predates the Web
- **Online gaming** — often uses its own protocols
- **Video calls** — use protocols optimized for real-time data

When people say "the internet" in daily life they usually mean the Web — but technically the internet is the whole infrastructure, and the Web is just the most popular thing running on it.

---

### Tim Berners-Lee's Greatest Decision

Here's something remarkable — Berners-Lee and CERN made the Web **completely free and open** in 1993, releasing it into the public domain with no patents, no licensing fees, nothing.

He could have been the richest person in history. Instead he gave it away, because he believed the Web's value came from **everyone being able to use it freely**.

He later said: _"This is for everyone"_ — which became the message displayed at the **2012 London Olympics opening ceremony**, where he sat at a computer on the stadium floor, tweeting those exact words to the world. 🌍