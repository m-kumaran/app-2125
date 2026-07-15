package com.ems.web

import com.varabyte.kobweb.compose.css.*
import com.varabyte.kobweb.compose.css.TransitionTimingFunction
import com.varabyte.kobweb.compose.css.functions.LinearGradient
import com.varabyte.kobweb.compose.css.functions.linearGradient
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.components.forms.ButtonStyle
import com.varabyte.kobweb.silk.components.forms.ButtonVars
import com.varabyte.kobweb.silk.components.layout.HorizontalDividerStyle
import com.varabyte.kobweb.silk.init.InitSilk
import com.varabyte.kobweb.silk.init.InitSilkContext
import com.varabyte.kobweb.silk.init.registerStyleBase
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.addVariantBase
import com.varabyte.kobweb.silk.style.base
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.selectors.after
import com.varabyte.kobweb.silk.theme.colors.palette.color
import com.varabyte.kobweb.silk.theme.colors.palette.link
import com.varabyte.kobweb.silk.theme.colors.palette.toPalette
import com.varabyte.kobweb.silk.theme.modifyStyleBase
import org.jetbrains.compose.web.css.*

val BrandBlueColor = Color.rgb(0x1F79BD)
val BrandBlueLightColor = Color.rgb(0x2f9ff5)
val BrandBlueColorInHex = toHex(BrandBlueColor.value)
val BrandGreenColor = Color.rgb(0x57B47A)
val BrandGreenColorInHex = toHex(BrandBlueColor.value)

enum class ZIndex(val value: Number) {
    NavHeader(1000),

    //SideMenu(2000),
    CookieConsent(3000),
    Toast(4000),
    OverlayModal(5000),
    Loading(6000),
}

private fun toHex(color: Int): String {
    val paddedHexString = color.toString(16).padStart(6, '0')
    return "#${paddedHexString.lowercase()}"
}

val lightGradient = linearGradient(LinearGradient.Direction.ToBottomRight) {
    add(BrandGreenColor)
    add(Colors.LightGreen)
    add(Colors.White)
    add(Colors.LightBlue)
    add(BrandBlueColor)
}

val darkGradient = linearGradient(LinearGradient.Direction.ToRight) {
    add(BrandGreenColor)
    add(BrandBlueColor)
}

val errorGradient = linearGradient(LinearGradient.Direction.ToRight) {
    add(Colors.IndianRed)
    add(BrandBlueColor)
}

val HeroContainerStyle = CssStyle {
    base { Modifier.fillMaxWidth().gap(2.cssRem) }
    Breakpoint.MD { Modifier.margin { top(10.vh) } }
}


val HoverUnderlineThickStyle = CssStyle {
    base {
        Modifier
            .position(Position.Relative)
            .textDecorationLine(TextDecorationLine.None)
    }
    after {
        Modifier
            .content("")
            .position(Position.Absolute)
            .left(0.px)
            .bottom((-4).px)
            .fillMaxWidth()
            .height(3.px)
            .backgroundColor(BrandGreenColor)
            .transform { scaleX(0) }
            .transformOrigin(TransformOrigin.Left)
            .transition(Transition.of("transform", 0.3.s, TransitionTimingFunction.Ease))
    }
    cssRule(":hover::after") {
        Modifier
            .transform { scaleX(1) }
    }
}

@InitSilk
fun initSiteStyles(ctx: InitSilkContext) {
    // This site does not need scrolling itself, but this is a good demonstration for how you might enable this in your
    // own site. Note that we only enable smooth scrolling unless the user has requested reduced motion, which is
    // considered a best practice.
    ctx.stylesheet.registerStyle("html") {
        cssRule(CSSMediaQuery.MediaFeature("prefers-reduced-motion", StylePropertyValue("no-preference"))) {
            Modifier.scrollBehavior(ScrollBehavior.Smooth)
        }
    }

    ctx.stylesheet.registerStyleBase("body") {
        Modifier.fontFamily(
            //"Roboto",
            "Raleway",
            "-apple-system", "BlinkMacSystemFont", "Segoe UI", "Raleway", "Roboto", "Oxygen", "Ubuntu",
            "Cantarell", "Fira Sans", "Droid Sans", "Helvetica Neue", "sans-serif"
        )
            .fontSize(18.px)
            .lineHeight(1.5)
    }

    // Silk dividers only extend 90% by default; we want full width dividers in our site
    ctx.theme.modifyStyleBase(HorizontalDividerStyle) {
        Modifier.fillMaxWidth()
    }
}

val HeadlineTextStyle = CssStyle.base {
    Modifier
        .fontSize(3.cssRem)
        .textAlign(TextAlign.Start)
        .lineHeight(1.2) //1.5x doesn't look as good on very large text
}

val SubheadlineTextStyle = CssStyle.base {
    Modifier
        .fontSize(1.cssRem)
        .textAlign(TextAlign.Start)
        .color(colorMode.toPalette().color.toRgb().copyf(alpha = 0.8f))
}

val CircleButtonVariant = ButtonStyle.addVariantBase {
    Modifier.padding(0.px).borderRadius(50.percent)
}

val UncoloredButtonVariant = ButtonStyle.addVariantBase {
    Modifier.setVariable(ButtonVars.BackgroundDefaultColor, Colors.Transparent)
}

val CustomStyle = CssStyle.base {
    Modifier.color(colorMode.toPalette().link.default)
}

val LoginImageStyle = CssStyle {
    base { Modifier.width(20.cssRem) }
    Breakpoint.ZERO { Modifier.width(5.cssRem) }
    Breakpoint.SM { Modifier.width(20.cssRem) }
    Breakpoint.MD { Modifier.width(20.cssRem) }
    Breakpoint.XL { Modifier.width(25.cssRem) }
}

val MessageStyle = CssStyle {
    base { Modifier.fontSize(1.cssRem) }
    Breakpoint.ZERO { Modifier.fontSize(0.8.cssRem) }
    Breakpoint.SM { Modifier.fontSize(1.cssRem) }
    Breakpoint.MD { Modifier.fontSize(1.cssRem) }
    Breakpoint.LG { Modifier.fontSize(1.cssRem) }
    Breakpoint.XL { Modifier.fontSize(1.cssRem) }
}
val FooterStyle = CssStyle.base {
    Modifier
        .backgroundColor(colorMode.toSitePalette().nearBackground)
        .margin(top=100.px)
        .padding(topBottom = 2.5.cssRem, leftRight = 5.percent)
}