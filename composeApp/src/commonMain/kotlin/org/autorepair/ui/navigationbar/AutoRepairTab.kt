package org.autorepair.ui.navigationbar

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import dev.icerock.moko.resources.compose.painterResource
import org.autorepair.MR
import org.autorepair.ui.BodyShopContent
import org.autorepair.ui.CarsContent
import org.autorepair.ui.ChatContent
import org.autorepair.ui.HomeContent
import org.autorepair.ui.SettingsContent
import org.autorepair.ui.manager.ChatListContent

@Composable
private fun createTabOptions(title: String, icon: Painter, index: UShort): TabOptions {
    return TabOptions(
        index = index,
        title = title,
        icon = icon,
    )
}

sealed class AutoRepairTab {

    object HomeTab : Tab {
        override val options: TabOptions
            @Composable
            get() = createTabOptions("Home", painterResource(MR.images.home_new_off), 0u)

        @Composable
        override fun Content() {
            HomeContent()
        }
    }

    object CarsTab : Tab {
        override val options: TabOptions
            @Composable
            get() = createTabOptions("Cars", painterResource(MR.images.cars_new_off), 1u)

        @Composable
        override fun Content() {
            CarsContent()
        }
    }

    object ChatTab : Tab {
        override val options: TabOptions
            @Composable
            get() = createTabOptions("Chat", painterResource(MR.images.chat), 2u)

        @Composable
        override fun Content() {
            ChatContent("")
        }
    }

    object SettingsTab : Tab {
        override val options: TabOptions
            @Composable
            get() = createTabOptions("Profile", painterResource(MR.images.profile_new_off), 4u)

        @Composable
        override fun Content() {
            SettingsContent()
        }
    }

    object BodyShopTab : Tab {
        override val options: TabOptions
            @Composable
            get() = createTabOptions("Shop", painterResource(MR.images.shop_new_off), 3u)

        @Composable
        override fun Content() {
            BodyShopContent()
        }
    }

    object ChatListTab : Tab {
        override val options: TabOptions
            @Composable
            get() = createTabOptions("", painterResource(MR.images.chat), 0u)

        @Composable
        override fun Content() {
            ChatListContent()
        }
    }
}
