import SwiftUI
import Firebase
import FirebaseCore

class AppDelegate: NSObject, UIApplicationDelegate {
    func application(_ application: UIApplication,
                     didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey : Any]? = nil) -> Bool {
        FirebaseApp.configure()
        Analytics.setAnalyticsCollectionEnabled(true)
      Crashlytics.crashlytics().setCrashlyticsCollectionEnabled(true)
      // Bật debug logging cho Crashlytics
              Crashlytics.crashlytics().setCustomValue(true, forKey: "debug_mode")
              // Bật debug logging cho Firebase
              FirebaseConfiguration.shared.setLoggerLevel(.debug)
        return true
    }
}

@main
struct iOSApp: App {
    
    @UIApplicationDelegateAdaptor(AppDelegate.self) var delegate
    
    var body: some Scene {
        WindowGroup {
            ContentView()
          Button("Crash") {
            Firebase.crashlytics.sendUnsentReports()
            fatalError("Crash was triggered")
          }
        }
    }
}
