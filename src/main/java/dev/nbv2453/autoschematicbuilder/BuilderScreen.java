package dev.nbv2453.autoschematicbuilder;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class BuilderScreen extends Screen {
    private String status = "Keine Schematic geladen";

    public BuilderScreen() {
        super(Text.literal("Auto Schematic Builder"));
    }

    @Override
    protected void init() {
        int center = width / 2;
        int top = height / 2 - 70;

        addDrawableChild(ButtonWidget.builder(Text.literal("Schematic laden (.litematic)"), button ->
                status = "Schematic-Import ist noch nicht implementiert.")
                .dimensions(center - 110, top, 220, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Bau starten"), button ->
                status = "Noch nicht bereit: Es ist keine Bau-Engine vorhanden.")
                .dimensions(center - 110, top + 30, 106, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Pause"), button ->
                status = "Es läuft derzeit kein Bauvorgang.")
                .dimensions(center + 4, top + 30, 106, 22).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Schließen"), button -> close())
                .dimensions(center - 110, top + 62, 220, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int center = width / 2;
        int top = height / 2 - 100;

        context.fill(center - 140, top, center + 140, top + 190, 0xEE151922);
        context.fill(center - 140, top, center + 140, top + 2, 0xFF55D6BE);
        context.drawCenteredTextWithShadow(textRenderer, title, center, top + 14, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, "FABRIC 1.21.11", center, top + 34, 0xFF9AA8B8);
        context.drawCenteredTextWithShadow(textRenderer, status, center, top + 145, 0xFFE2E8F0);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
