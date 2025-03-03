import SwiftUI
import Firebase
import ComposeApp
import FirebaseCore
import FirebaseMessaging

class AppDelegate: NSObject, UIApplicationDelegate {

      var window: UIWindow?

  func application(_ application: UIApplication,
                   didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey : Any]?) -> Bool {

      let statusBarAppearance = UIView(frame: UIApplication.shared.statusBarFrame)
      statusBarAppearance.backgroundColor = .clear
      window?.addSubview(statusBarAppearance)

      FirebaseApp.configure()
      NotifierManager.shared.initialize(configuration: NotificationPlatformConfigurationIos(showPushNotification: true))
      
    return true
  }

  func application(_ application: UIApplication, didRegisterForRemoteNotificationsWithDeviceToken deviceToken: Data) {
        Messaging.messaging().apnsToken = deviceToken
  }
}

@main
struct iOSApp: App {

    @UIApplicationDelegateAdaptor(AppDelegate.self) var delegate

    init(){
        KoinKt.doInitKoinIos()
      }
	var body: some Scene {
		WindowGroup {
			ContentView()
		}
	}
}
