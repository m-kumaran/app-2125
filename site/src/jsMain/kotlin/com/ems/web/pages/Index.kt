package com.ems.web.pages

import androidx.compose.runtime.Composable
import com.ems.web.layouts.PageLayoutData
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.core.Page
import com.varabyte.kobweb.core.PageContext
import com.varabyte.kobweb.core.data.add
import com.varabyte.kobweb.core.init.InitRoute
import com.varabyte.kobweb.core.init.InitRouteContext
import com.varabyte.kobweb.core.layout.Layout
import com.varabyte.kobweb.framework.annotations.DelicateApi
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import org.jetbrains.compose.web.css.AlignContent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Text

@InitRoute
fun initHomePage(ctx: InitRouteContext) = ctx.data.add(PageLayoutData("eMediSpace"))

@OptIn(DelicateApi::class)
@Page
@Layout("com.ems.web.layouts.PageLayout")
@Composable
fun IndexPage(ctx: PageContext) {
    SimpleGrid(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.px)
            .columnGap(10.px)
            .rowGap(20.px)
            .alignContent(AlignContent.SpaceEvenly),
        numColumns = numColumns(1, sm = 1, md = 1, lg = 2),
    ) {
        Box() {
            Text("Test app-2125")
        }

    }
}