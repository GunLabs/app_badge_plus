Pod::Spec.new do |s|
  s.name             = 'app_badge_plus'
  s.version          = '0.1.0'
  s.summary          = 'Workspace-local app icon badge plugin reused across Flutter apps.'
  s.description      = <<-DESC
Local Flutter plugin that exposes a simple API to update the application icon badge count on iOS and Android.
  DESC
  s.homepage         = 'https://github.com/GuntherLau/flutter_workspace'
  s.license          = { :file => '../LICENSE' }
  s.author           = { 'GuntherLau' => 'dev@gtd.internal' }
  s.source           = { :path => '.' }
  s.source_files     = 'Classes/**/*'
  s.public_header_files = 'Classes/**/*.h'
  s.dependency 'Flutter'
  s.platform         = :ios, '11.0'
  s.swift_version    = '5.0'
  s.static_framework = true

  s.pod_target_xcconfig = {
    'DEFINES_MODULE' => 'YES',
    'EXCLUDED_ARCHS[sdk=iphonesimulator*]' => 'i386'
  }
  s.user_target_xcconfig = {
    'EXCLUDED_ARCHS[sdk=iphonesimulator*]' => 'i386'
  }
end
