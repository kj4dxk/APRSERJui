package org.aprserjui
import kotlin.test.*
class DesktopStateTest {
 @Test fun openingAPanelReplacesThePreviousPanelAndClosingInactivePanelIsSafe(){
  val dock=DockState<String>();var sources by dock.flag("Sources");var tools by dock.flag("Tools")
  assertFalse(dock.isOpen);sources=true;assertTrue(sources);tools=true
  assertTrue(tools);assertFalse(sources);sources=false;assertTrue(tools)
  tools=false;assertFalse(dock.isOpen)
 }
 @Test fun themeHonorsExplicitChoicesAndOtherwiseFollowsSystem(){
  for(systemDark in listOf(false,true)) {assertTrue(useLightTheme("light",systemDark));assertFalse(useLightTheme("dark",systemDark));assertEquals(!systemDark,useLightTheme("system",systemDark))}
 }
}
