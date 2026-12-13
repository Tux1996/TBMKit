package com.techbymoe.tbmkit.icons

import com.techbymoe.tbmkit.icons.category.TBMCommunicationIcons
import com.techbymoe.tbmkit.icons.category.TBMConnectivityIcons
import com.techbymoe.tbmkit.icons.category.TBMDevelopmentIcons
import com.techbymoe.tbmkit.icons.category.TBMFilesIcons
import com.techbymoe.tbmkit.icons.category.TBMFinanceIcons
import com.techbymoe.tbmkit.icons.category.TBMHardwareIcons
import com.techbymoe.tbmkit.icons.category.TBMHealthIcons
import com.techbymoe.tbmkit.icons.category.TBMMediaIcons
import com.techbymoe.tbmkit.icons.category.TBMNavigationIcons
import com.techbymoe.tbmkit.icons.category.TBMNetworkingIcons
import com.techbymoe.tbmkit.icons.category.TBMProductivityIcons
import com.techbymoe.tbmkit.icons.category.TBMSecurityIcons
import com.techbymoe.tbmkit.icons.category.TBMShoppingIcons
import com.techbymoe.tbmkit.icons.category.TBMSmartHomeIcons
import com.techbymoe.tbmkit.icons.category.TBMSystemSettingsIcons
import com.techbymoe.tbmkit.icons.category.TBMTransportationIcons

/**
 * TBMKit's icon catalog, organized by category to mirror SF Symbols'
 * grouping — `TBMIcons.Navigation.ChevronRight`,
 * `TBMIcons.Communication.Mail`, and so on. Every glyph is drawn as real
 * vector geometry (see [TBMIconDrawer]), not a bitmap asset, so it recolors
 * and rescales with no separate density buckets.
 *
 * Current coverage is 82 icons across all 16 categories the spec calls
 * for — a real, working set, not the full 150+ target yet. See TASKS.md
 * for exactly which categories have how many and what's deferred; adding
 * more icons to an existing category file (or a new one) doesn't change
 * this object's own shape.
 */
object TBMIcons {
    val Navigation = TBMNavigationIcons
    val Communication = TBMCommunicationIcons
    val Media = TBMMediaIcons
    val Files = TBMFilesIcons
    val Networking = TBMNetworkingIcons
    val Connectivity = TBMConnectivityIcons
    val SmartHome = TBMSmartHomeIcons
    val Security = TBMSecurityIcons
    val Finance = TBMFinanceIcons
    val Shopping = TBMShoppingIcons
    val SystemSettings = TBMSystemSettingsIcons
    val Development = TBMDevelopmentIcons
    val Hardware = TBMHardwareIcons
    val Transportation = TBMTransportationIcons
    val Health = TBMHealthIcons
    val Productivity = TBMProductivityIcons
}
