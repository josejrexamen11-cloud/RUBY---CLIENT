package com.starclient.gui;

import com.starclient.module.ClientModule;
import com.starclient.module.ModuleRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class StarClickGui extends Screen {
    private static final int PANEL_WIDTH = 330;
    private static final int PANEL_HEIGHT = 285;
    private static final int RED = 0xFFE23B45;
    private static final int PANEL = 0xF018181C;
    private static final int CARD = 0xFF24242B;
    private static final int MUTED = 0xFFAAAAB4;

    public StarClickGui() {
        super(Component.literal("Star Client"));
    }

    @Override
    protected void init() {
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;
        int x = left + 16;
        int y = top + 62;
        int index = 0;

        for (ClientModule module : ModuleRegistry.all()) {
            final ClientModule selected = module;
            int column = index % 2;
            int row = index / 2;
            int buttonX = x + column * 151;
            int buttonY = y + row * 43;
            addRenderableWidget(Button.builder(label(selected), button -> {
                selected.toggle();
                button.setMessage(label(selected));
            }).bounds(buttonX, buttonY, 143, 34).build());
            index++;
        }

        addRenderableWidget(Button.builder(Component.literal("CLOSE"), button -> onClose())
                .bounds(left + PANEL_WIDTH - 92, top + PANEL_HEIGHT - 39, 76, 25)
                .build());
    }

    private static Component label(ClientModule module) {
        return Component.literal((module.isEnabled() ? "●  " : "○  ") + module.getName());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;

        graphics.fill(left - 2, top - 2, left + PANEL_WIDTH + 2, top + PANEL_HEIGHT + 2, RED);
        graphics.fill(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, PANEL);
        graphics.fill(left, top, left + PANEL_WIDTH, top + 43, 0xFF101014);
        graphics.fill(left, top + 42, left + PANEL_WIDTH, top + 44, RED);

        graphics.drawString(font, "STAR", left + 16, top + 14, 0xFFFFD700, false);
        graphics.drawString(font, "CLIENT", left + 55, top + 14, 0xFFFFFFFF, false);
        graphics.drawString(font, "MOD MENU  /  RIGHT SHIFT", left + 16, top + 49, MUTED, false);
        graphics.drawString(font, "CLIENT MODULES", left + 16, top + 58, RED, false);

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        if (minecraft != null) minecraft.setScreen(null);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
