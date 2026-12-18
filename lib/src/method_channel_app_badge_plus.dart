import 'package:flutter/services.dart';

import 'app_badge_plus_platform_interface.dart';

class MethodChannelAppBadgePlus extends AppBadgePlusPlatform {
  MethodChannelAppBadgePlus({MethodChannel? channel})
      : _channel = channel ?? const MethodChannel('app_badge_plus');

  final MethodChannel _channel;

  @override
  Future<void> updateBadge(int count) {
    return _channel.invokeMethod<void>('updateBadge', <String, Object?>{
      'count': count,
    });
  }

  @override
  Future<bool> isSupported() async {
    final bool? supported = await _channel.invokeMethod<bool>('isSupported');
    return supported ?? false;
  }
}
