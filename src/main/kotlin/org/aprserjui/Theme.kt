// SPDX-License-Identifier: AGPL-3.0-only
package org.aprserjui
import androidx.compose.material.*
import androidx.compose.ui.graphics.Color
fun useLightTheme(preference:String?,systemDark:Boolean)=when(preference){"light"->true;"dark"->false;else->!systemDark}
fun desktopColors(preference:String?,systemDark:Boolean):Colors = if(useLightTheme(preference,systemDark))
 lightColors(primary=Color(0xFF006349),secondary=Color(0xFF006C76),surface=Color(0xFFF1F6F5))
 else darkColors(primary=Color(0xFF72E4C3),secondary=Color(0xFF80D4DB),background=Color(0xFF0E1B22),surface=Color(0xFF15252D))
