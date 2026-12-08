// SPDX-License-Identifier: AGPL-3.0-only
package org.aprserjui
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class InformationTone { INFORMATION, ERROR }
@OptIn(ExperimentalLayoutApi::class)
@Composable fun InformationRibbon(message:String,modifier:Modifier=Modifier,tone:InformationTone=InformationTone.INFORMATION,
 busy:Boolean=false,actions:@Composable RowScope.()->Unit={}) {
 val color=if(tone==InformationTone.ERROR)MaterialTheme.colors.error else MaterialTheme.colors.primary
 Column(modifier.fillMaxWidth().background(color.copy(alpha=.12f)).padding(10.dp)) {
  SelectionContainer {Text(message)}
  if(busy)LinearProgressIndicator(Modifier.fillMaxWidth().padding(top=6.dp))
  FlowRow(horizontalArrangement=Arrangement.spacedBy(6.dp)){actions()}
 }
}
