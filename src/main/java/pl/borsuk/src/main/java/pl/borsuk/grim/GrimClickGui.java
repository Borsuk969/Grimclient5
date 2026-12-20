package pl.borsuk.grim;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class GrimClickGui extends Screen {
    public GrimClickGui() { super(Text.literal("Grim Client 1.0")); }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int left = this.width / 2 - 150;
        int top = this.height / 2 - 100;
        int right = this.width / 2 + 150;
        int bottom = this.height / 2 + 100;
        context.fill(left, top, right, bottom, 0xE8171420);
        context.fill(left, top, right, top + 3, 0xFF9B59FF);
        context.drawText(this.textRenderer, "GRIM CLIENT", left + 14, top + 14, 0xFFFFFFFF, false);
        context.drawText(this.textRenderer, "1.0  |  Fabric 1.21.4", left + 14, top + 30, 0xFFBFA7D8, false);
        context.drawText(this.textRenderer, "VISUAL", left + 14, top + 62, 0xFFCB9CFF, false);
        context.drawText(this.textRenderer, "FullBright  -  planned", left + 14, top + 80, 0xFFFFFFFF, false);
        context.drawText(this.textRenderer, "X-Ray       -  planned", left + 14, top + 96, 0xFFFFFFFF, false);
        context.drawText(this.textRenderer, "MOVEMENT", left + 164, top + 62, 0xFFCB9CFF, false);
        context.drawText(this.textRenderer, "Speed       -  planned", left + 164, top + 80, 0xFFFFFFFF, false);
        context.drawText(this.textRenderer, "ESC to close", left + 14, bottom - 20, 0xFFBFA7D8, false);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
