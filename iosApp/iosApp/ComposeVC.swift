import SwiftUI
import UIKit


struct ComposeVC: UIViewControllerRepresentable {
    private let builder: () -> UIViewController

    init(_ builder: @escaping () -> UIViewController) {
        self.builder = builder
    }

    func makeUIViewController(context: Context) -> UIViewController {
        builder()
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {
        // No state updates needed here
    }
}
