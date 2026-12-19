// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "OpengraphicaCapacitorStylus",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "OpengraphicaCapacitorStylus",
            targets: ["StylusPlugin"])
    ],
    dependencies: [
        .package(name: "capacitor-ios", path: "example-app/ios/App/CapApp-SPM/symlinks/capacitor-ios")
    ],
    targets: [
        .target(
            name: "StylusPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-ios")
            ],
            path: "ios/Sources/StylusPlugin"),
        .testTarget(
            name: "StylusPluginTests",
            dependencies: ["StylusPlugin"],
            path: "ios/Tests/StylusPluginTests")
    ]
)