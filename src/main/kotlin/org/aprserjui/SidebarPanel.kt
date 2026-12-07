// SPDX-License-Identifier: AGPL-3.0-only
package org.aprserjui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** A bounded sibling of the map, with fixed heading/actions and independently scrollable content. */
@Composable fun SidebarPanel(title:String,modifier:Modifier=Modifier,onClose:()->Unit,closeLabel:String="Close",
 headerActions:@Composable RowScope.()->Unit={},content:@Composable ColumnScope.()->Unit) {
 Surface(modifier) {
  Column(Modifier.fillMaxSize().padding(16.dp)) {
   Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically) {
    Text(title,fontSize=18.sp,fontWeight=FontWeight.Bold,color=MaterialTheme.colors.primary)
    Spacer(Modifier.weight(1f))
    headerActions()
    RibbonCommand(closeLabel,action=onClose)
   }
   Divider()
   content()
  }
 }
}
