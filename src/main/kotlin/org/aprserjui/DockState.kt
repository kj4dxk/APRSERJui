// SPDX-License-Identifier: AGPL-3.0-only
package org.aprserjui
import androidx.compose.runtime.*
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty
/** One active auxiliary panel; closing it reveals the caller's saved default pane. */
class DockState<K:Any> {
 var active:K? by mutableStateOf(null)
  private set
 val isOpen get()=active!=null
 fun open(key:K){active=key}
 fun close(){active=null}
 fun flag(key:K)=object:ReadWriteProperty<Any?,Boolean> {
  override fun getValue(thisRef:Any?,property:KProperty<*>)=active==key
  override fun setValue(thisRef:Any?,property:KProperty<*>,value:Boolean){if(value)open(key) else if(active==key)close()}
 }
}
