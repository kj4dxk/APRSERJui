// SPDX-License-Identifier: AGPL-3.0-only
package org.aprserjui
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable fun ChoiceMenu(label:String,value:String,choices:List<Pair<String,String>>,modifier:Modifier=Modifier,help:String=label,onSelect:(String)->Unit) {
 var expanded by remember {mutableStateOf(false)}
 Box(modifier) {
  HelpOutlinedButton(help,onClick={expanded=true},modifier=Modifier.fillMaxWidth(),fill=true) {
   Column(Modifier.weight(1f)) {HelpText(label,fontSize=10.sp,color=MaterialTheme.colors.onSurface.copy(alpha=.65f));HelpText(choices.firstOrNull {it.first==value}?.second?:value,fontSize=13.sp)}
   Text("▾")
  }
  DropdownMenu(expanded=expanded,onDismissRequest={expanded=false},modifier=Modifier.heightIn(max=380.dp)) {
   choices.forEach {(key,title)->HelpMenuItem("Choose $title for ${label.lowercase()}. $help",onClick={onSelect(key);expanded=false}) {HelpText(title,fontWeight=if(key==value)FontWeight.Bold else FontWeight.Normal)}}
  }
 }
}
