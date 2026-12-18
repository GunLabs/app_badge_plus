import 'app_badge_plus_platform_interface.dart';

class AppBadgePlus {
  AppBadgePlus._();

  /// 设置应用图标角标数字。如果 [count] <= 0 则清除角标。
  static Future<void> updateBadge(int count) async {
    await AppBadgePlusPlatform.instance.updateBadge(count);
  }

  /// 检查当前平台是否支持角标（iOS 一直为 true，Android 取决于 Launcher 支持情况）。
  static Future<bool> isSupported() {
    return AppBadgePlusPlatform.instance.isSupported();
  }
}
