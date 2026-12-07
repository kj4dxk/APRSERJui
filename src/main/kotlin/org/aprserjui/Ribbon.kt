// SPDX-License-Identifier: AGPL-3.0-only
package org.aprserjui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val LocalHintDelayMillis = staticCompositionLocalOf { 650 }
private val muted:Color @Composable get() = if(MaterialTheme.colors.isLight) Color(0xFF47565C) else Color(0xFFA2B4BE)

@OptIn(ExperimentalFoundationApi::class)
@Composable private fun Hint(text:String,content:@Composable ()->Unit) {
 TooltipArea(delayMillis=LocalHintDelayMillis.current,tooltip={
  Surface(color=Color(0xFF263740),contentColor=Color.White,elevation=8.dp,shape=RoundedCornerShape(6.dp)) {
   Text(text,Modifier.widthIn(max=380.dp).padding(12.dp),fontSize=13.sp)
  }
 },content=content)
}

@Composable fun RibbonTab(label:String,selected:Boolean,onClick:()->Unit) {
 Column(Modifier.width(96.dp),horizontalAlignment=Alignment.CenterHorizontally) {
  Tab(selected,onClick,Modifier.height(36.dp)) {Text(label,maxLines=1,color=if(selected)MaterialTheme.colors.primary else MaterialTheme.colors.onSurface)}
  Spacer(Modifier.width(40.dp).height(3.dp).background(if(selected)MaterialTheme.colors.primary else Color.Transparent))
 }
}

@Composable fun RibbonTabs(tabs:List<String>,selected:String,expanded:Boolean,onSelect:(String)->Unit,onToggle:()->Unit,pinnedTab:String="Help") {
 Row(Modifier.fillMaxWidth().background(MaterialTheme.colors.surface),verticalAlignment=Alignment.CenterVertically) {
  Row(Modifier.weight(1f).horizontalScroll(rememberScrollState())) {
   tabs.filter {it!=pinnedTab}.forEach {label->RibbonTab(label,selected==label && expanded){onSelect(label)}}
  }
  if(pinnedTab in tabs) RibbonTab(pinnedTab,selected==pinnedTab && expanded){onSelect(pinnedTab)}
  RibbonCommand(if(expanded)"Hide ribbon" else "Show ribbon",action=onToggle)
 }
}

@Composable fun RibbonCommands(selected:String,content:@Composable RowScope.()->Unit) {
 key(selected) {
  Row(Modifier.fillMaxWidth().background(if(MaterialTheme.colors.isLight)Color(0xFFDEECE9) else Color(0xFF203940))
   .horizontalScroll(rememberScrollState()).padding(horizontal=8.dp,vertical=4.dp),content=content)
 }
}

@Composable fun RibbonCommandGroup(label:String,commands:@Composable RowScope.()->Unit) {
 Column(Modifier.padding(horizontal=8.dp),horizontalAlignment=Alignment.CenterHorizontally) {
  Row(Modifier.height(34.dp),verticalAlignment=Alignment.CenterVertically,content=commands)
  Text(label,color=muted,fontSize=11.sp)
 }
 Divider(Modifier.height(48.dp).width(1.dp))
}

@Composable fun RibbonCommand(label:String,enabled:Boolean=true,icon:ImageVector?=null,action:()->Unit) {
 Hint(label) {TextButton(onClick=action,enabled=enabled) {
  if(icon!=null) {Icon(icon,null,Modifier.size(16.dp));Spacer(Modifier.width(6.dp))}
  Text(label)
 }}
}
