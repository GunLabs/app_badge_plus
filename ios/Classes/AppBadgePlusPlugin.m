#import "AppBadgePlusPlugin.h"
#if __has_include(<app_badge_plus/app_badge_plus-Swift.h>)
#import <app_badge_plus/app_badge_plus-Swift.h>
#else
#import "app_badge_plus-Swift.h"
#endif

@implementation AppBadgePlusPlugin
+ (void)registerWithRegistrar:(NSObject<FlutterPluginRegistrar>*)registrar {
  [SwiftAppBadgePlusPlugin registerWithRegistrar:registrar];
}
@end
