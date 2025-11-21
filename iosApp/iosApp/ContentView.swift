import SwiftUI
import Shared

struct ContentView: View {
    var body: some View {
        TabView {
            // Embeds the Posts screen from Kotlin
            ComposeVC { ViewsKt.postListComposeViewController() }
                .tabItem { Label("Posts", systemImage: "doc.plaintext") }

            // Embeds the Users screen from Kotlin
            ComposeVC { ViewsKt.userListComposeViewController() }
                .tabItem { Label("Users", systemImage: "person.3") }
        }
    }
}
