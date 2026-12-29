import SwiftUI
import KeyguardShared

struct DebugSettingsView: View {
    @Environment(SettingsModel.self) private var settingsModel
    let item: SettingsItemSnapshot

    private var s: DebugSettingsSnapshot { settingsModel.debugSettings }

    var body: some View {
        SettingsForm(ready: s.loaded) {
            if !s.loaded {
                ProgressView()
            }
        }
        .navigationTitle(item.title)
        .observing(
            start: { settingsModel.startDebugSettingsObservation() },
            stop: { settingsModel.stopDebugSettingsObservation() }
        )
    }
}
