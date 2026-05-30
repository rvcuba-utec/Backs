#import "@preview/theorion:0.6.0": *
// #import cosmos.simple: *
#import cosmos.fancy: *
// #import cosmos.rainbow: *
// #import cosmos.clouds: *
#show: show-theorion

#set page(paper: "a4")
#set heading(numbering: "1.1")
#set text(lang: "en")
#set par(first-line-indent: 1em, justify: true)

= HTML

#definition(
  "HTML",
)[HyperText Markup Launcher. Describe la estructura de una página web, mas no su funcionamiento, funciona como un *árbol gerárquico*]

== Elements of Html
Elemento que está incluido en el tag ```html<p class="editor-note">My cat</p>```

- `!DOCTYPE`: Instrucción que indica la versión del HTML
- `html`: Engloba todo el contenido
- `head`: Elemento que contiene información general de la página web (no aparece pero)
  - `meta`: Provides the #highlight([metadata])
  - `title`: Official name of the webpage, text that goes in the tab
- `body`: Contiene
  - `ol`: Ordered List
  - `li`: Item of the list

== Responsive Web Design
HTML es por defecto responsivo y fluido por loq que si creo una página web sin usar CSS en absoluto, el navegador de igual manera ajustará la web para entrar en el `viewport`


= CSS

#definition(
  "CSS",
)[Cascading Style Sheets. Describe como son representados los elementos HTML en las páginas web]

Usa _Cascading Style Sheets_ (las reglas escritas después sobreescriben las anteriores)

== Elements of CSS

- `Ruleset`: Estructura base de CSS.
- `Selector`: Define a que elemento se le aplicarán los estilos.
- `Declaration`: Cada una de las reglas dentro de los brackets.
- `Property`: Forma en la que se pueda estilizar un elemento `HTML`.

```scss
p {
    color: red;
}
```

In this case `p` is the selector, `color` is the property, `red` is the property value, `color: red` is a declaration.

```scss
.box {}     // selects via id
#unique{}   // selects a class
a[title]{}  // selects explicitly the attribute , targets each `<a>` that has `title` attribute in it
a:hover{}   // selects an element in a specific state
```

== CSS Frameworks
- *Bootstrap* and *Tailwind CSS*

= JavaScript
- Lenguaje de alto nivel: De tipado debil
- Lenguaje multiparadigma
