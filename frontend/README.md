# Frontend

React Native application scaffold for LifeLine AI.

## Architecture

- `src/navigation` for root and nested navigators
- `src/screens` for feature screens
- `src/hooks` for ViewModel-style custom hooks
- `src/components` for reusable UI primitives
- `src/theme` for tokens, spacing, and colors
- `src/services` for API and integration clients
- `src/utils` for shared helpers
- `src/assets` for static resources

## Design Rules
- Screens stay presentation-focused.
- ViewModel hooks mediate between screens and services.
- Network access lives in services, not components.
- Shared UI is built as reusable primitives.
- Feature modules should be composed from small, testable parts.
