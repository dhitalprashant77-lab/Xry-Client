package com.gatos.mod.ui;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

import com.gatos.mod.FourGatos;
import com.gatos.mod.modules.MovementCoordinator;
import com.gatos.mod.modules.EntityVisualizer;
import com.gatos.mod.modules.EquipmentManager;

/**
 * UtilityConfigScreen: Professional configuration GUI for the Xry Client Utility Mod.
 * 
 * Features:
 * - Toggle buttons for all three core utility modules
 * - Clean, intuitive interface layout
 * - Real-time module state management
 * - Proper screen lifecycle management
 */
public class UtilityConfigScreen extends Screen {
	
	private static final int BUTTON_WIDTH = 150;
	private static final int BUTTON_HEIGHT = 20;
	private static final int BUTTON_PADDING = 10;
	
	private ButtonWidget flightToggleButton;
	private ButtonWidget glowToggleButton;
	private ButtonWidget autoTotemToggleButton;
	
	public UtilityConfigScreen() {
		super(Text.literal("Xry Client Configuration"));
	}
	
	@Override
	protected void init() {
		super.init();
		
		// Retrieve module instances
		MovementCoordinator movementCoordinator = FourGatos.getMovementCoordinator();
		EntityVisualizer entityVisualizer = FourGatos.getEntityVisualizer();
		EquipmentManager equipmentManager = FourGatos.getEquipmentManager();
		
		// Calculate button positions
		int centerX = this.width / 2;
		int startY = this.height / 4;
		
		// Create Flight Toggle Button
		flightToggleButton = this.addDrawableChild(new ButtonWidget(
			centerX - BUTTON_WIDTH / 2,
			startY,
			BUTTON_WIDTH,
			BUTTON_HEIGHT,
			Text.literal("Flight: " + (movementCoordinator != null && movementCoordinator.isFlightEnabled() ? "ON" : "OFF")),
			button -> {
				if (movementCoordinator != null) {
					movementCoordinator.toggleFlight(this.client);
					button.setMessage(Text.literal("Flight: " + (movementCoordinator.isFlightEnabled() ? "ON" : "OFF")));
				}
			}
		));
		
		// Create Entity Glow Toggle Button
		glowToggleButton = this.addDrawableChild(new ButtonWidget(
			centerX - BUTTON_WIDTH / 2,
			startY + BUTTON_HEIGHT + BUTTON_PADDING,
			BUTTON_WIDTH,
			BUTTON_HEIGHT,
			Text.literal("Entity Glow: " + (entityVisualizer != null && entityVisualizer.isEnabled() ? "ON" : "OFF")),
			button -> {
				if (entityVisualizer != null) {
					entityVisualizer.toggleVisualization();
					button.setMessage(Text.literal("Entity Glow: " + (entityVisualizer.isEnabled() ? "ON" : "OFF")));
				}
			}
		));
		
		// Create Auto-Totem Toggle Button
		autoTotemToggleButton = this.addDrawableChild(new ButtonWidget(
			centerX - BUTTON_WIDTH / 2,
			startY + (BUTTON_HEIGHT + BUTTON_PADDING) * 2,
			BUTTON_WIDTH,
			BUTTON_HEIGHT,
			Text.literal("Auto-Totem: " + (equipmentManager != null && equipmentManager.isEnabled() ? "ON" : "OFF")),
			button -> {
				if (equipmentManager != null) {
					equipmentManager.toggleAutoEquip();
					button.setMessage(Text.literal("Auto-Totem: " + (equipmentManager.isEnabled() ? "ON" : "OFF")));
				}
			}
		));
	}
	
	@Override
	public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
		// Draw semi-transparent background
		this.fillGradient(matrices, 0, 0, this.width, this.height, 0xc0101010, 0xd0101010);
		
		// Draw title text
		int centerX = this.width / 2;
		this.textRenderer.draw(
			matrices,
			this.title,
			(float)(centerX - this.textRenderer.getWidth(this.title) / 2),
			20.0f,
			0xffffff
		);
		
		// Draw section labels
		drawLabel(matrices, "Movement", centerX, 60);
		drawLabel(matrices, "Entity Enhancement", centerX, 120);
		drawLabel(matrices, "Equipment", centerX, 180);
		
		// Call parent render to draw buttons
		super.render(matrices, mouseX, mouseY, delta);
	}
	
	/**
	 * Helper method to draw section labels on the screen.
	 */
	private void drawLabel(MatrixStack matrices, String label, int centerX, int y) {
		this.textRenderer.draw(
			matrices,
			label,
			(float)(centerX - this.textRenderer.getWidth(label) / 2),
			(float)y,
			0xaaaaaa
		);
	}
	
	@Override
	public boolean shouldCloseOnEsc() {
		return true;
	}
	
	@Override
	public void onClose() {
		super.onClose();
	}
}