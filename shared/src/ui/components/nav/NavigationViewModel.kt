package org.rushmi0.penny.ui.components.nav

import androidx.lifecycle.ViewModel

class NavigationViewModel : ViewModel()
interface NavigationSurface
class NavigationSurfaceImpl(val viewModel: NavigationViewModel) : NavigationSurface
