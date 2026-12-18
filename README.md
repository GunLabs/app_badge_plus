# app_badge_plus

A Flutter app icon badge plugin, adapted from the open source
[app_badge_plus](https://github.com/windows7lake/app_badge_plus) project with a
unified Dart API:

```dart
import 'package:app_badge_plus/app_badge_plus.dart';

await AppBadgePlus.updateBadge(3); // Set the badge to 3
await AppBadgePlus.updateBadge(0); // Clear the badge
final supported = await AppBadgePlus.isSupported();
```

## Installation

```yaml
dependencies:
  app_badge_plus:
    git:
      url: https://github.com/GunLabs/app_badge_plus.git
      ref: v0.1.0
```

## Platform support

| Platform | Details |
|----------|---------|
| iOS      | Sets the app badge with `UNUserNotificationCenter`/`UIApplication` |
| Android  | Uses a custom native implementation covering mainstream vendor launchers |

## License

MIT — see the [LICENSE](LICENSE) file.

## Acknowledgements

- Upstream project: <https://github.com/windows7lake/app_badge_plus>
