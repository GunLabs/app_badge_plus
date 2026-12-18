import 'dart:io';

import 'package:flutter_test/flutter_test.dart';

void main() {
  test('public package metadata is ready for release', () {
    final pubspec = File('pubspec.yaml').readAsStringSync();
    final readme = File('README.md').readAsStringSync();
    final license = File('LICENSE').readAsStringSync();
    final changelog = File('CHANGELOG.md').readAsStringSync();
    expect(pubspec, contains('name: app_badge_plus'));
    expect(pubspec, contains('version: 0.1.0'));
    expect(pubspec, contains("publish_to: 'none'"));
    expect(pubspec, isNot(contains('Workspace-local')));
    expect(license, contains('MIT License'));
    expect(license, contains('Gunther Lau'));
    expect(readme, contains('https://github.com/GunLabs/app_badge_plus.git'));
    expect(readme, isNot(contains('团队内部')));
    expect(readme, isNot(contains('Workspace-local')));
    expect(changelog, contains('## 0.1.0'));
  });
}
