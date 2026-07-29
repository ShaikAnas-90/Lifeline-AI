# Navigation Flow

```mermaid
flowchart TD
    Splash[Splash / Boot] --> AuthCheck{Authenticated?}
    AuthCheck -- No --> Onboarding[Onboarding]
    Onboarding --> SignIn[Sign In]
    Onboarding --> SignUp[Sign Up]
    SignIn --> Home[Home Dashboard]
    SignUp --> Home
    AuthCheck -- Yes --> Home
    Home --> Emergency[Emergency]
    Home --> Chat[AI Chat]
    Home --> Hospitals[Hospitals]
    Home --> Profile[Profile]
    Profile --> Settings[Settings]
    Hospitals --> HospitalDetails[Hospital Details]
    Emergency --> SOS[SOS / Emergency Actions]
```

## Navigation Layers
- Root stack for bootstrap and auth state
- Bottom tab navigator for primary app sections
- Nested stacks for feature detail pages
- Modal routes for emergency confirmation and permission prompts

## Primary Routes
- Splash
- Onboarding
- Sign In
- Sign Up
- Home
- Emergency
- AI Chat
- Hospitals
- Hospital Details
- Profile
- Settings
