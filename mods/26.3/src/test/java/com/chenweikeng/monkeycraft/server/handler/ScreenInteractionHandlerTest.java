package com.chenweikeng.monkeycraft.server.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.mojang.blaze3d.platform.InputConstants;
import org.junit.jupiter.api.Test;

class ScreenInteractionHandlerTest {
  @Test
  void translatesProtocolMouseButtonsToSdlButtons() {
    assertEquals(
        InputConstants.MOUSE_BUTTON_LEFT, ScreenInteractionHandler.toMinecraftMouseButton(0));
    assertEquals(
        InputConstants.MOUSE_BUTTON_RIGHT, ScreenInteractionHandler.toMinecraftMouseButton(1));
    assertEquals(
        InputConstants.MOUSE_BUTTON_MIDDLE, ScreenInteractionHandler.toMinecraftMouseButton(2));
    assertEquals(InputConstants.MOUSE_BUTTON_8, ScreenInteractionHandler.toMinecraftMouseButton(7));
  }
}
