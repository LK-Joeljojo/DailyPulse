//
// Created by berthold on 07/10/2026.
// Copyright (c) 2026 orgName. All rights reserved.
//

import SwiftUI
import shared


struct AboutListView : View{
    private struct RowItem: Hashable {
        let title: String
        let subtitle: String
    }
    private let items: [RowItem] = {
        let platform = Platform()
        platform.logSystemInfo()

        var result: [RowItem] = [
        .init(
            title: "Operating System",
            subtitle: "\(platform.osName) \(platform.osVersion)"
        ),
        .init(
            title: "Device",
            subtitle: platform.deviceModel
        ),
        .init(
            title: "Density",
            subtitle: "@\(platform.density)x"
        ),
        ]
        return result
    }()

    var body: some View {
        List {
            ForEach(items, id: \.self) {
                item in
                VStack(alignment: .leading){
                    Text(item.title).font(.fontnote).foregroundStyle(.secondary)
                    Text(item.subtitle).font(.body).foregroundStyle(.primary)
                }
                .padding(.vertical, 4)
            }
        }
    }
}
#Preview {
    AboutListView ()
}