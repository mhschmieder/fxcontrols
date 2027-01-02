/*
 * MIT License
 *
 * Copyright (c) 2020, 2027 Mark Schmieder. All rights reserved.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 *
 * This file is part of the fxcontrols Library
 *
 * You should have received a copy of the MIT License along with the fxcontrols
 * Library. If not, see <https://opensource.org/licenses/MIT>.
 *
 * Project: https://github.com/mhschmieder/fxcontrols
 */
package com.mhschmieder.fxcontrols.control;

import com.mhschmieder.fxcontrols.action.BackgroundColorChoices;
import com.mhschmieder.fxcontrols.action.ExportActions;
import com.mhschmieder.fxcontrols.action.FileActions;
import com.mhschmieder.fxcontrols.action.LabeledActionFactory;
import com.mhschmieder.fxcontrols.action.SettingsActions;
import com.mhschmieder.fxcontrols.action.WindowSizeActions;
import com.mhschmieder.fxcontrols.action.XAction;
import com.mhschmieder.fxcontrols.action.XActionGroup;
import com.mhschmieder.fxcontrols.action.XActionUtilities;
import com.mhschmieder.fxcontrols.util.RegionUtilities;
import com.mhschmieder.fxgraphics.image.ImageUtilities;
import com.mhschmieder.fxgraphics.paint.ColorConstants;
import com.mhschmieder.jcontrols.control.ButtonUtilities;

import java.util.ResourceBundle;

import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.OverrunStyle;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.Tooltip;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

/**
 * {@code LabeledControlFactory} is a factory class for minimizing copy/paste
 * code for shared design patterns regarding controls such as action buttons.
 */
public final class LabeledControlFactory {

    // NOTE: We must substitute "." for resource directory tree delimiters.
    public static final String BUNDLE_NAME = "properties.ActionLabels";
    public static final double LABEL_EDITOR_WIDTH_DEFAULT = 320.0d;

    /**
     * The default constructor is disabled, as this is a static factory class.
     */
    private LabeledControlFactory() {
    }

    public static Button getButton( final String label,
                                    final Font font,
                                    final double buttonWidth,
                                    final double buttonHeight ) {
        final Button button = getButton( label, font, buttonWidth );
        button.setPrefHeight( buttonHeight );

        return button;
    }

    public static Button getButton( final String label,
                                    final Font font,
                                    final double buttonWidth ) {
        final Button button = new Button( label );
        if ( font != null ) {
            button.setFont( font );
        }
        button.setAlignment( Pos.CENTER );

        button.setPrefWidth( buttonWidth );

        return button;
    }

    public static Button getButton( final String label,
                                    final Font font,
                                    final double buttonWidth,
                                    final String backColorCss,
                                    final String borderColorCss,
                                    final String borderWidthCss,
                                    final String iconFilename,
                                    final double iconWidth,
                                    final double iconHeight ) {
        final Button button = getButton( label,
                                         font,
                                         buttonWidth,
                                         backColorCss,
                                         borderColorCss,
                                         borderWidthCss );

        final ImageView icon = ImageUtilities.createIcon( iconFilename,
                                                          iconWidth,
                                                          iconHeight );
        button.setGraphic( icon );
        button.setGraphicTextGap( 8.0d );

        return button;
    }

    public static Button getButton( final String label,
                                    final Font font,
                                    final double buttonWidth,
                                    final String backColorCss,
                                    final String borderColorCss,
                                    final String borderWidthCss ) {
        return getButton( label,
                          font,
                          buttonWidth,
                          backColorCss,
                          borderColorCss,
                          borderWidthCss,
                          "6" );
    }

    public static Button getButton( final String label,
                                    final Font font,
                                    final double buttonWidth,
                                    final String backColorCss,
                                    final String borderColorCss,
                                    final String borderWidthCss,
                                    final String borderRadiusCss ) {
        final Button button = getButton( label,
                                         font,
                                         buttonWidth,
                                         backColorCss,
                                         "white",
                                         borderColorCss,
                                         borderWidthCss,
                                         borderRadiusCss );

        return button;
    }

    public static Button getButton( final String label,
                                    final Font font,
                                    final double buttonWidth,
                                    final String backColorCss,
                                    final String foreColorCss,
                                    final String borderColorCss,
                                    final String borderWidthCss,
                                    final String borderRadiusCss ) {
        final Button button = getButton( label,
                                         font,
                                         buttonWidth,
                                         backColorCss,
                                         foreColorCss,
                                         borderColorCss,
                                         borderWidthCss,
                                         borderRadiusCss,
                                         null );

        return button;
    }

    public static Button getButton( final String label,
                                    final Font font,
                                    final double buttonWidth,
                                    final String backColorCss,
                                    final String foreColorCss,
                                    final String borderColorCss,
                                    final String borderWidthCss,
                                    final String borderRadiusCss,
                                    final String borderInsetsCss ) {
        final Button button = getButton( label, font, buttonWidth );

        ControlUtilities.applyLabeledButtonStyle( button,
                                                  backColorCss,
                                                  foreColorCss,
                                                  borderColorCss,
                                                  borderWidthCss,
                                                  borderRadiusCss,
                                                  borderInsetsCss );

        return button;
    }

    public static Button getIconButton( final String svgImage,
                                        final double buttonWidth,
                                        final double buttonHeight,
                                        final Color backgroundColor,
                                        final String tooltipText ) {
        final SVGPath buttonIcon = ControlUtilities.getSvgImage( svgImage );

        final Button button = new Button();
        button.setShape( buttonIcon );
        button.setBackground( RegionUtilities.makeRegionBackground(
                backgroundColor ) );

        button.setMinSize( buttonWidth, buttonHeight );
        button.setPrefSize( buttonWidth, buttonHeight );
        button.setMaxSize( buttonWidth, buttonHeight );

        if ( ( tooltipText != null ) && !tooltipText.isEmpty() ) {
            final Tooltip tooltip = new Tooltip( tooltipText );
            button.setTooltip( tooltip );
        }

        return button;
    }

    public static ToggleButton getToggleButton( final String label,
                                                final Font font,
                                                final double buttonWidth,
                                                final double buttonHeight ) {
        final ToggleButton toggleButton = new ToggleButton( label );
        if ( font != null ) {
            toggleButton.setFont( font );
        }
        toggleButton.setAlignment( Pos.CENTER );

        toggleButton.setPrefSize( buttonWidth, buttonHeight );

        return toggleButton;
    }

    public static Label getLabel( final String labelText,
                                  final Font font,
                                  final double prefWidth ) {
        final Label label = getLabel( labelText, font );
        label.setPrefWidth( prefWidth );

        return label;
    }

    public static Label getLabel( final String labelText,
                                  final Font font ) {
        return getLabel( labelText, font, Pos.CENTER );
    }

    public static Label getLabel( final String labelText,
                                  final Font font,
                                  final Pos position ) {
        final Label label = new Label( labelText );
        if ( font != null ) {
            label.setFont( font );
        }
        label.setAlignment( position );

        // Text Alignment relates specifically to word wrap alignment.
        label.setTextAlignment( TextAlignment.CENTER );
        label.setWrapText( true );

        return label;
    }

    public static Label getLabel( final String labelText,
                                  final Font font,
                                  final Paint textFill,
                                  final double prefWidth ) {
        final Label label = getLabel( labelText, font, textFill );
        label.setPrefWidth( prefWidth );

        return label;
    }

    public static Label getLabel( final String labelText,
                                  final Font font,
                                  final Paint textFill ) {
        final Label label = getLabel( labelText, font );
        label.setTextFill( textFill );

        return label;
    }

    public static Button getHelpButton( final boolean needsGraphic ) {
        final Button helpButton = ControlUtilities.getLabeledButton( "Help",
                                                                     null,
                                                                     "help-button" );

        if ( needsGraphic ) {
            final ImageView helpIcon = ImageUtilities.getImageView(
                    "/icons/led24/Help16.png",
                    true );
            helpButton.setGraphic( helpIcon );
        }

        return helpButton;
    }

    public static Button getPageSetupButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/yusukeKamiyamane/diagone/Setup16.png" );

        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "file",
                                               "pageSetup",
                                               button,
                                               null );

        return button;
    }

    public static Button getPrintButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/everaldo/FilePrint16.png" );

        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "file",
                                               "print",
                                               button,
                                               null );

        return button;
    }

    public static Button getOpenButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/led24/PageWhiteZip16.png" );

        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "file",
                                               "open",
                                               button,
                                               null );

        return button;
    }

    public static Button getSaveAsButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/everaldo/FileSaveAs16.png" );

        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "file",
                                               "saveAs",
                                               button,
                                               null );

        return button;
    }

    public static Button getApplyButton( final String objectType ) {
        final String buttonLabel = "Apply";
        final String tooltipText = buttonLabel + " Changes to " + objectType;

        return ControlUtilities.getLabeledButton( buttonLabel,
                                                  tooltipText,
                                                  "apply-button" );
    }

    public static Button getCancelButton( final String objectType ) {
        final String buttonLabel = "Cancel";
        final String tooltipText = buttonLabel + " Changes to " + objectType
                                   + " and Close Window";

        return ControlUtilities.getLabeledButton( buttonLabel,
                                                  tooltipText,
                                                  "cancel-button" );
    }

    public static Button getCancelExportButton() {
        return ControlUtilities.getLabeledButton( "Cancel Export",
                                                  null,
                                                  "cancel-button" );
    }

    public static Button getCancelImportButton() {
        return ControlUtilities.getLabeledButton( "Cancel Import",
                                                  null,
                                                  "cancel-button" );
    }

    public static Button getCancelReportButton( final String tooltipText ) {
        return ControlUtilities.getLabeledButton( "Cancel Report",
                                                  tooltipText,
                                                  "cancel-button" );
    }

    public static Button getDoneButton( final String objectType,
                                        final boolean modal ) {
        final String buttonLabel = modal
                                   ? "OK"
                                   : "Apply and Close";
        final String tooltipText = "Apply Changes to " + objectType
                                   + " and Close Window";

        final String cssStyleId = modal
                                  ? "ok-button"
                                  : "apply-and-close-button";

        return ControlUtilities.getLabeledButton( buttonLabel,
                                                  tooltipText,
                                                  cssStyleId );
    }

    public static Button getExportGraphicsButton( final String tooltipText ) {
        return ControlUtilities.getLabeledButton( "Export Graphics",
                                                  tooltipText,
                                                  "export-button" );
    }

    public static Button getGenerateReportButton( final String tooltipText ) {
        return ControlUtilities.getLabeledButton( "Generate Report",
                                                  tooltipText,
                                                  "generate-report-button" );
    }

    public static Button getGraphicsImportButton( final String tooltipText ) {
        return ControlUtilities.getLabeledButton( "Import Graphics",
                                                  tooltipText,
                                                  "import-button" );
    }

    public static Button getHelpAlternateButton() {
        return ControlUtilities.getLabeledButton( "Additional Help",
                                                  null,
                                                  "help-alternate-button" );
    }

    public static Button getInsertButton( final String objectType ) {
        final String buttonLabel = "Insert";
        final String tooltipText = buttonLabel + " New " + objectType;

        return ControlUtilities.getLabeledButton( buttonLabel,
                                                  tooltipText,
                                                  "insert-button" );
    }

    public static String getFileMruHeader( final int mruFileNumber ) {
        final ResourceBundle resourceBundle = ResourceBundle.getBundle(
                BUNDLE_NAME );
        final String fileMruNumber = "mru" + mruFileNumber;
        final String fileMruHeader = ButtonUtilities.getButtonText(
                "file",
                fileMruNumber,
                resourceBundle );
        return fileMruHeader;
    }

    public static Button getResetButton( final String propertiesCategory ) {
        final String buttonLabel = "Reset";
        final String tooltipText = "Set Default " + propertiesCategory;

        return ControlUtilities.getLabeledButton( buttonLabel,
                                                  tooltipText,
                                                  "reset-button" );
    }

    public static Button getRevertButton( final String objectType ) {
        final String buttonLabel = "Revert";
        final String tooltipText = buttonLabel + " Changes to " + objectType;

        return ControlUtilities.getLabeledButton( buttonLabel,
                                                  tooltipText,
                                                  "revert-button" );
    }

    public static Button getSaveButton( final String propertiesCategory ) {
        final String buttonLabel = "Save";
        final String tooltipText = "Save Current " + propertiesCategory;

        return ControlUtilities.getLabeledButton( buttonLabel,
                                                  tooltipText,
                                                  "save-button" );
    }

    public static ToggleButton getTextWrapToggleButton() {
        final ToggleButton toggleButton = ControlUtilities.getIconToggleButton(
                "/icons/everaldo/MultiRow16.png" );

        final String tooltipText = "Toggle Wrap Text Mode";
        toggleButton.setTooltip( new Tooltip( tooltipText ) );

        return toggleButton;
    }

    public static Button getRefreshButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/deviantArt/shlyapnikova/miniIconSet/Update16.png" );
        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "view",
                                               "refresh",
                                               button,
                                               null );
        return button;
    }

    public static Button getResetButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/nineteenEightySeven/FormReset16.png" );
        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "view",
                                               "reset",
                                               button,
                                               null );
        return button;
    }

    public static Button getResetButton( final XAction resetAction ) {
        return ControlUtilities.getLabeledButton( resetAction, "reset-button" );
    }

    public static String getEditPropertiesLabel() {
        final ResourceBundle resourceBundle = ResourceBundle.getBundle(
                BUNDLE_NAME );
        return ButtonUtilities.getButtonText( "edit",
                                              "properties",
                                              resourceBundle );
    }

    public static int getEditPropertiesMnemonicIndex() {
        final ResourceBundle resourceBundle = ResourceBundle.getBundle(
                BUNDLE_NAME );
        final int editPropertiesMnemonicIndex
                = ControlUtilities.getMnemonicIndex( "edit",
                                                     "properties",
                                                     resourceBundle );
        return editPropertiesMnemonicIndex;
    }

    public static Button getNavigateBackButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/ahaSoft/Back16.png" );
        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "navigate",
                                               "back",
                                               button,
                                               null );
        return button;
    }

    public static Button getNavigateForwardButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/ahaSoft/Forward16.png" );
        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "navigate",
                                               "forward",
                                               button,
                                               null );
        return button;
    }

    public static Button getExportSessionLogButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/everaldo/Txt2Mimetype16.png" );

        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "export",
                                               "sessionLog",
                                               button,
                                               null );

        return button;
    }

    public static Button getImportTableDataButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/led24/DocExcelCsv16.png" );

        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "import",
                                               "tableData",
                                               button,
                                               null );

        return button;
    }

    public static Button getImportVectorGraphicsButton() {
        final Button button = ControlUtilities.getIconButton(
                "/icons/oxygenIcons/SvgMimeType16.png" );

        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "import",
                                               "vectorGraphics",
                                               button,
                                               null );

        return button;
    }

    @SuppressWarnings( "nls" )
    public static Button getEditNotesButton( final String tooltipText ) {
        final Button editNotesButton = ControlUtilities.getLabeledButton(
                "Edit Notes",
                tooltipText,
                "edit-notes-button" );
        final ImageView editNotesIcon = ImageUtilities.getImageView(
                "/icons/visualIdiot/Notes16.png",
                true );
        editNotesButton.setGraphic( editNotesIcon );
        return editNotesButton;
    }

    public static XToggleButton getDisplayToggleButton( final String targetName,
                                                        final boolean applyAspectRatio,
                                                        final boolean selected ) {
        final String selectedText = "Visible";
        final String deselectedText = "Hidden";
        final String tooltipText = "Click to Toggle " + targetName
                                   + " Display Between Visible and Hidden";

        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        //  auto-selects the foreground for text fill, but we override.
        return new XToggleButton( selectedText,
                                  deselectedText,
                                  tooltipText,
                                  "visible-toggle",
                                  applyAspectRatio,
                                  3.0d,
                                  false,
                                  selected );
    }

    @SuppressWarnings( "nls" )
    public static XToggleButton getIncludeExcludeToggleButton( final String targetName,
                                                               final boolean applyAspectRatio,
                                                               final boolean selected ) {
        final String selectedText = "Include";
        final String deselectedText = "Exclude";
        final String tooltipText = "Click to Toggle " + targetName
                                   + " Display Between Include and Exclude";

        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        // auto-selects the foreground for text fill, but we override.
        final XToggleButton toggleButton = new XToggleButton( selectedText,
                                                              deselectedText,
                                                              tooltipText,
                                                              "included-toggle",
                                                              applyAspectRatio,
                                                              3.0d,
                                                              false,
                                                              selected );

        return toggleButton;
    }

    public static Button getPredictButton() {
        return ControlUtilities.getLabeledButton( BUNDLE_NAME,
                "tools",
                "predict",
                ColorConstants.PREDICT_BACKGROUND_COLOR );
    }

    public static Button getPredictButton( final XAction predictAction ) {
        return ControlUtilities.getLabeledButton(
                predictAction,
                ColorConstants.PREDICT_BACKGROUND_COLOR );
    }

    public static Button getCancelButton() {
        return ControlUtilities.getLabeledButton( BUNDLE_NAME,
                "tools",
                "cancel",
                ColorConstants.CANCEL_BACKGROUND_COLOR );
    }

    public static Button getClearButton() {
        return ControlUtilities.getLabeledButton( BUNDLE_NAME,
                "tools",
                "clear",
                ColorConstants.CLEAR_BACKGROUND_COLOR );
    }

    public static Button getClearButton( final XAction clearAction ) {
        return ControlUtilities.getLabeledButton(
                clearAction,
                ColorConstants.CLEAR_BACKGROUND_COLOR );
    }

    public static Menu getWindowSizeMenu( final WindowSizeActions windowSizeActions,
                                          final boolean maximumSizeSupported ) {
        final XActionGroup windowSizeActionGroup
                = LabeledActionFactory.makeWindowSizeActionGroup(
                windowSizeActions,
                maximumSizeSupported );
        final Menu windowSizeMenu = XActionUtilities.createMenu(
                windowSizeActionGroup );
        return windowSizeMenu;
    }

    public static Menu getBackgroundColorMenu( final BackgroundColorChoices backgroundColorChoices ) {
        final XActionGroup backgroundColorChoiceGroup
                = LabeledActionFactory.getBackgroundColorChoiceGroup(
                backgroundColorChoices );
        final Menu backgroundColorMenu = XActionUtilities.createMenu(
                backgroundColorChoiceGroup );
        return backgroundColorMenu;
    }

    public static Menu getExportMenu( final ExportActions exportActions,
                                      final boolean vectorGraphicsSupported,
                                      final boolean renderedGraphicsSupported ) {
        final XActionGroup exportActionGroup
                = LabeledActionFactory.getExportActionGroup( exportActions,
                                                             vectorGraphicsSupported,
                                                             renderedGraphicsSupported );
        final Menu exportMenu
                = XActionUtilities.createMenu( exportActionGroup );
        return exportMenu;
    }

    public static Menu getFileMenu( final FileActions fileActions,
                                    final boolean vectorGraphicsSupported,
                                    final boolean renderedGraphicsSupported ) {
        final XActionGroup fileActionGroup
                = LabeledActionFactory.getFileActionGroup( fileActions,
                                                           vectorGraphicsSupported,
                                                           renderedGraphicsSupported );
        final Menu fileMenu = XActionUtilities.createMenu( fileActionGroup );
        return fileMenu;
    }

    public static Menu getSettingsMenu( final SettingsActions settingsActions,
                                        final boolean maximumSizeSupported ) {
        final XActionGroup settingsActionGroup
                =
                LabeledActionFactory.getSettingsActionGroup( settingsActions,
                                                               maximumSizeSupported );
        final Menu settingsMenu = XActionUtilities.createMenu(
                settingsActionGroup );
        return settingsMenu;
    }

    public static Button getLayerCreateButton(
            final XAction layerCreateAction ) {
        return ControlUtilities.getLabeledButton( layerCreateAction,
                                                  "create-button" );
    }

    public static Button getLayerDeleteButton(
            final XAction layerDeleteAction ) {
        return ControlUtilities.getLabeledButton( layerDeleteAction,
                                                  "delete-button" );
    }

    public static XToggleButton getSurfaceBypassedToggleButton( final boolean applyAspectRatio,
                                                                final double aspectRatio,
                                                                final boolean wordWrap,
                                                                final boolean selected ) {
        final String selectedText = "Bypassed";
        final String deselectedText = "Enabled";
        final String tooltipText =
                "Click to Toggle Surface Status Between Bypassed and "
                + "Enabled";

        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        //  auto-selects the foreground for text fill, but we override.
        final XToggleButton toggleButton = new XToggleButton( selectedText,
                                                              deselectedText,
                                                              tooltipText,
                                                              "bypass-toggle",
                                                              applyAspectRatio,
                                                              aspectRatio,
                                                              wordWrap,
                                                              selected );

        return toggleButton;
    }

    public static CheckBox getUseAirAttenuationCheckBox( final XAction useAirAttenuationAction ) {
        return ControlUtilities.getLabeledCheckBox( useAirAttenuationAction );
    }

    public static Label getSplRangeLabel() {
        return ControlUtilities.getLabeledLabel( BUNDLE_NAME,
                                                 "settings",
                                                 "splRange" );
    }

    public static CheckBox getAutoRangeSplCheckBox() {
        return ControlUtilities.getLabeledCheckBox( BUNDLE_NAME,
                                                    "settings",
                                                    "autoRangeSpl" );
    }

    public static Label getDitheringLabel() {
        return ControlUtilities.getLabeledLabel( BUNDLE_NAME,
                                                 "test",
                                                 "ditheringAmount" );
    }

    public static CheckBox getUseDitheringCheckBox() {
        return ControlUtilities.getLabeledCheckBox( BUNDLE_NAME,
                                                    "test",
                                                    "useDithering" );
    }

    public static XToggleButton getPolarityToggleButton( final boolean applyAspectRatio,
                                                         final boolean selected ) {
        final String selectedText = "Reversed";
        final String deselectedText = "Normal";
        final String tooltipText =
                "Click to Toggle Polarity Status Between Normal and "
                + "Reversed";

        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        // auto-selects the foreground for text fill; we use a custom fill.
        final XToggleButton toggleButton = new XToggleButton( selectedText,
                                                              deselectedText,
                                                              tooltipText,
                                                              "polarity"
                                                              + "-toggle",
                                                              applyAspectRatio,
                                                              3.0d,
                                                              false,
                                                              selected );

        return toggleButton;
    }

    public static XToggleButton getMuteToggleButton( final boolean applyAspectRatio,
                                                     final boolean selected ) {
        final String selectedText = "Muted";
        final String deselectedText = "Mute";
        final String tooltipText
                = "Click to Toggle Mute Status Between Muted and Unmuted";

        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        // auto-selects the foreground for text fill; we use a custom fill.
        final XToggleButton toggleButton = new XToggleButton( selectedText,
                                                              deselectedText,
                                                              tooltipText,
                                                              "mute-toggle",
                                                              applyAspectRatio,
                                                              3.0d,
                                                              false,
                                                              selected );

        return toggleButton;
    }

    public static ToggleButton getSingleFilterToggleButton( final int filterNumber,
                                                            final boolean applyAspectRatio,
                                                            final boolean selected ) {
        final String selectedText = filterNumber + " Bypassed";
        final String deselectedText = filterNumber + " Enabled";
        final String tooltipText = "Bypass/Enable Filter";

        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        //  auto-selects the foreground for text fill, but we mimic legacy apps.
        // NOTE: "selected" means "bypassed" and "deselected" means "enabled".
        final ToggleButton toggleButton = getProcessingToggleButton(
                selectedText,
                deselectedText,
                tooltipText,
                applyAspectRatio,
                4.0d,
                false,
                selected );

        // NOTE: Single filter toggle buttons are typically used in dense
        //  layouts with many filters and columns, so it is better to clip the
        //  text than to have an ellipsis (the default overrun handler)
        //  potentially cut off even the all-important filter number.
        toggleButton.setTextOverrun( OverrunStyle.CLIP );

        return toggleButton;
    }

    @SuppressWarnings( "nls" )
    public static XToggleButton getProcessingToggleButton( final String selectedText,
                                                           final String deselectedText,
                                                           final String tooltipText,
                                                           final boolean applyAspectRatio,
                                                           final double aspectRatio,
                                                           final boolean wordWrap,
                                                           final boolean selected ) {
        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        //  auto-selects the foreground for text fill, but we mimic legacy apps.
        // NOTE: "selected" means "bypassed" and "deselected" means "enabled".
        final XToggleButton toggleButton = new XToggleButton( selectedText,
                                                              deselectedText,
                                                              tooltipText,
                                                              "bypass-toggle",
                                                              applyAspectRatio,
                                                              aspectRatio,
                                                              wordWrap,
                                                              selected );

        return toggleButton;
    }

    public static ToggleButton getParametricToggleButton( final boolean applyAspectRatio ) {
        final ToggleButton toggleButton = getProcessingFilterToggleButton(
                "Parametric",
                applyAspectRatio,
                false );

        return toggleButton;
    }

    public static XToggleButton getProcessingFilterToggleButton( final String filterName,
                                                                 final boolean applyAspectRatio,
                                                                 final boolean selected ) {
        final XToggleButton toggleButton = getFilterToggleButton( filterName,
                                                                  applyAspectRatio,
                                                                  2.0d,
                                                                  true,
                                                                  selected );

        return toggleButton;
    }

    public static XToggleButton getFilterToggleButton( final String filterName,
                                                       final boolean applyAspectRatio,
                                                       final double aspectRatio,
                                                       final boolean wordWrap,
                                                       final boolean selected ) {
        final String selectedText = filterName + " Bypassed";
        final String deselectedText = filterName + " Enabled";
        final String tooltipText = "Bypass/Enable " + filterName
                                   + " Filter";

        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        // auto-selects the foreground for text fill, but we mimic legacy apps.
        // NOTE: "selected" means "bypassed" and "deselected" means "enabled".
        final XToggleButton toggleButton = getProcessingToggleButton(
                selectedText,
                deselectedText,
                tooltipText,
                applyAspectRatio,
                aspectRatio,
                wordWrap,
                selected );

        return toggleButton;
    }

    public static XToggleButton getHighLowPassToggleButton( final String filterName,
                                                            final boolean applyAspectRatio,
                                                            final boolean selected ) {
        final String selectedText = "Bypassed";
        final String deselectedText = "Enabled";
        final String tooltipText = "Bypass/Enable " + filterName
                                   + " Filter";

        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        // auto-selects the foreground for text fill, but we mimic legacy apps.
        // NOTE: "selected" means "bypassed" and "deselected" means "enabled".
        final XToggleButton toggleButton = getProcessingToggleButton(
                selectedText,
                deselectedText,
                tooltipText,
                applyAspectRatio,
                4.0d,
                false,
                selected );

        return toggleButton;
    }

    public static ToggleButton getGeneralAllPassToggleButton( final boolean applyAspectRatio ) {
        final ToggleButton toggleButton = getProcessingFilterToggleButton(
                "All Pass",
                applyAspectRatio,
                true );

        return toggleButton;
    }

    public static ToggleButton getEqualizationToggleButton( final boolean applyAspectRatio ) {
        // NOTE: We only have to abbreviate when in the channel strip context.
        final String filterName = applyAspectRatio
                                  ? "Equalization"
                                  : "EQ";
        final ToggleButton toggleButton = getProcessingFilterToggleButton(
                filterName,
                applyAspectRatio,
                false );

        return toggleButton;
    }

    public static ToggleButton getAllFiltersToggleButton( final boolean applyAspectRatio,
                                                          final boolean selected ) {
        final String selectedText = "<<<";
        final String deselectedText = ">>>";
        final String tooltipText = "Bypass/Enable All Filters";

        // NOTE: JavaFX CSS automatically darkens unselected buttons, and
        // auto-selects the foreground for text fill, but we mimic legacy apps.
        // NOTE: "selected" means "bypassed" and "deselected" means "enabled".

        return getProcessingToggleButton( selectedText,
                                          deselectedText,
                                          tooltipText,
                                          applyAspectRatio,
                                          4.0d,
                                          false,
                                          selected );
    }

    public static Button getAddRowButton( final String type ) {
        return getAddElementButton( type, "Row" );
    }

    public static Button getAddElementButton( final String type,
                                              final String rowOrColumn ) {
        final String buttonLabel = "Add " + type;
        final String tooltipText = "Add New " + type + " after Selected "
                                   + rowOrColumn;

        return ControlUtilities.getLabeledButton( buttonLabel,
                                                  tooltipText,
                                                  "add-element-button" );
    }

    public static Button getAddColumnButton( final String type ) {
        return getAddElementButton( type, "Column" );
    }

    public static Button getRemoveElementButton( final String type ) {
        final String buttonLabel = "Remove " + type;
        final String tooltipText = "Remove Selected " + type + "(s) from Table";

        return ControlUtilities.getLabeledButton( buttonLabel,
                                                  tooltipText,
                                                  "remove-element-button" );
    }

    public static Button getImportGraphics3dsButton() {
        // Get the label from the localized properties file.
        final String buttonLabel = ControlUtilities.getLabeledControlLabel(
                BUNDLE_NAME,
                "import",
                "graphics3ds",
                false );

        // Get the icon from JAR-local resources. This one is in fxcadgui lib.
        final ImageView icon = ImageUtilities.createIcon(
                "/icons/deviantArt/psferox/Studio3dMax16.png" );

        // Make a button that has both an icon and a label, as this button will
        // be used in a top-level layout, not a menu or a toolbar.
        final Button button = new Button( buttonLabel, icon );

        // Set the tool tip, drop-shadow effect, etc.
        ControlUtilities.setControlProperties( BUNDLE_NAME,
                                               "import",
                                               "graphics3ds",
                                               button,
                                               null );

        return button;
    }

    /**
     * Creates and returns a unitless NumberAxis with the given upper and lower
     * bound.
     *
     * @param pAxisLabel  The name to display for this axis
     * @param pLowerBound The lower bound for this axis, i.e. min plottable
     *                    value
     * @param pUpperBound The upper bound for this axis, i.e. max plottable
     *                    value
     * @param pTickUnit   The tick unit, i.e. space between tick marks
     * @param pAxisSide   The side of the hose chart to show the axis on
     * @return A unitless Number Axis
     */
    public static NumberAxis getUnitlessAxis( final String pAxisLabel,
                                              final double pLowerBound,
                                              final double pUpperBound,
                                              final double pTickUnit,
                                              final Side pAxisSide ) {
        // Make sure the outer ticks are whole numbers or else all tick labels
        // get too long to avoid overlap (and also are less usable).
        final double axisMin = StrictMath.floor( pLowerBound );
        final double axisMax = StrictMath.ceil( pUpperBound );

        final NumberAxis unitlessAxis = new NumberAxis( pAxisLabel,
                                                        axisMin,
                                                        axisMax,
                                                        pTickUnit );

        unitlessAxis.setTickMarkVisible( true );
        unitlessAxis.setTickLabelsVisible( true );
        unitlessAxis.setMinorTickCount( 6 );

        unitlessAxis.setSide( pAxisSide );

        return unitlessAxis;
    }
}
