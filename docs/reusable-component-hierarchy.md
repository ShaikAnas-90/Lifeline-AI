# Reusable Component Hierarchy

```mermaid
graph TD
    App[App Shell] --> Nav[Navigation Container]
    App --> Theme[Theme Provider]
    Nav --> Layout[Layout Shells]
    Layout --> Card[Card]
    Layout --> Header[Screen Header]
    Layout --> Section[Section Wrapper]
    Layout --> Form[Form Field]
    Layout --> Button[Primary Button]
    Layout --> IconButton[Icon Button]
    Layout --> Chip[Status Chip]
    Layout --> Alert[Alert Banner]
    Layout --> Empty[Empty State]
    Layout --> ListItem[List Item]
    Layout --> Modal[Modal Sheet]
```

## Component Tiers
- Primitives: buttons, text, icons, spacers, chips
- Composites: cards, list items, input rows, headers
- Feature components: emergency panels, hospital cards, chat bubbles
- Layout components: screens, sections, modal sheets

## Reuse Rules
- Keep components presentational by default
- Pass data and handlers through props
- Avoid embedding API calls inside reusable UI primitives
- Preserve accessibility and responsive behavior across screen sizes
