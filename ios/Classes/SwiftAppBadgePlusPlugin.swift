import Flutter
import UIKit

public class SwiftAppBadgePlusPlugin: NSObject, FlutterPlugin {
  public static func register(with registrar: FlutterPluginRegistrar) {
    let channel = FlutterMethodChannel(name: "app_badge_plus", binaryMessenger: registrar.messenger())
    let instance = SwiftAppBadgePlusPlugin()
    registrar.addMethodCallDelegate(instance, channel: channel)
  }

  public func handle(_ call: FlutterMethodCall, result: @escaping FlutterResult) {
    switch call.method {
    case "updateBadge":
      guard let arguments = call.arguments as? [String: Any],
            let count = arguments["count"] as? Int else {
        result(FlutterError(code: "INVALID_ARGUMENT", message: "Expected `count` integer argument", details: nil))
        return
      }
      DispatchQueue.main.async {
        UIApplication.shared.applicationIconBadgeNumber = max(0, count)
        result(nil)
      }
    case "isSupported":
      result(true)
    default:
      result(FlutterMethodNotImplemented)
    }
  }
}
