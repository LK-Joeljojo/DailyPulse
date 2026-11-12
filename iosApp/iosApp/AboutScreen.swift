//
// Created by berthold on 07/10/2026.
// Copyright (c) 2026 orgName. All rights reserved.
//

import swiftUI

struct AboutScreen: View{
    var body: some View {
        NavigationStack {
            AboutListView().navigationTitle("About Device")
        }
    }
}
#Preview {
    AboutScreen ()
}