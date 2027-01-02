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
package com.mhschmieder.fxcontrols.action;

import com.mhschmieder.fxcontrols.control.LabeledControlFactory;
import org.controlsfx.control.action.Action;

import java.util.Collection;

public class LabeledActionFactory {

    // NOTE: We must substitute "." for resource directory tree delimiters.
    public static final String BUNDLE_NAME = "properties.ActionLabels";

    /**
     * The default constructor is disabled, as this is a static utilities class.
     */
    private LabeledActionFactory() {
    }

    public static XActionGroup getFileActionGroup( final FileActions fileActions,
                                                   final boolean vectorGraphicsSupported,
                                                   final boolean renderedGraphicsSupported ) {
        final Collection< Action > fileActionCollection
                = fileActions.getFileActionCollection( vectorGraphicsSupported,
                                                       renderedGraphicsSupported );

        // TODO: Review whether this is the correct bundle name to use for this
        //  action group.
        return ActionFactory.makeActionGroup( fileActionCollection,
                                              LabeledControlFactory.BUNDLE_NAME,
                                              "file",
                                              null );
    }

    public static XAction getFileNewProjectAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         "newProject",
                                         "/icons/oxygenIcons/FileNew16.png" );
    }

    public static XAction getFileOpenProjectAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         "openProject",
                                         "/icons/insomnia/tango"
                                         + "/DocumentOpen16.png" );
    }

    public static XAction getCloseWindowAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         "closeWindow",
                                         "/icons/happyIconStudio"
                                         + "/CloseWindowBlack16.png" );
    }

    public static XAction getFileSaveProjectAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         "saveProject",
                                         "/icons/everaldo/FileSave16.png" );
    }

    public static XAction getFileSaveProjectAsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         "saveProjectAs",
                                         "/icons/everaldo/FileSaveAs16.png" );
    }

    public static XAction getFileProjectPropertiesAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         "projectProperties",
                                         "/icons/everaldo/PackageEditors16"
                                         + ".png" );
    }

    // TODO: Load an icon that is a stylized representation of the MRU number.
    public static XAction makeFileMruAction( final int mruFileNumber ) {
        // Make sure the MRU File items self-hide if empty and disabled.
        final String fileMruNumber = "mru" + mruFileNumber;
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         fileMruNumber,
                                         null,
                                         true );
    }

    public static XAction getExitAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         "exit",
                                         "/icons/damieng/StopRed16.png" );
    }

    public static XActionGroup getExportActionGroup( final ExportActions exportActions,
                                                     final boolean vectorGraphicsSupported,
                                                     final boolean renderedGraphicsSupported ) {
        final Collection< Action > exportActionCollection
                = exportActions.getExportActionCollection(
                vectorGraphicsSupported,
                renderedGraphicsSupported );

        return ActionFactory.makeActionGroup( exportActionCollection,
                                              BUNDLE_NAME,
                                              "export",
                                              "/icons/happyIconStudio"
                                              + "/ExportBlack16.png" );
    }

    public static XAction getExportTableDataAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "export",
                                         "tableData",
                                         "/icons/led24/DocExcelCsv16.png" );
    }

    public static XAction getExportSpreadsheetDataAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "export",
                                         "spreadsheetData",
                                         "/icons/led24/PageWhiteExcel16.png" );
    }

    public static XAction getExportRasterGraphicsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "export",
                                         "rasterGraphics",
                                         "/icons/fatCow/FileExtensionJpg16"
                                         + ".png" );
    }

    public static XAction getExportVectorGraphicsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "export",
                                         "vectorGraphics",
                                         "/icons/fatCow/FileExtensionPdf16"
                                         + ".png" );
    }

    public static XAction getExportRenderedGraphicsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "export",
                                         "renderedGraphics",
                                         "/icons/fatCow/FileExtensionEps16"
                                         + ".png" );
    }

    public static XActionGroup getEditActionGroup( final EditActions editActions ) {
        final Collection< Action > editActionCollection
                = editActions.getEditActionCollection();

        return ActionFactory.makeActionGroup( editActionCollection,
                                              BUNDLE_NAME,
                                              "edit",
                                              null );
    }

    public static XAction getEditUndoAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "undo",
                                         "/icons/deviantArt/hbons/discovery"
                                         + "/EditUndo16.png" );
    }

    public static XAction getEditRedoAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "redo",
                                         "/icons/deviantArt/hbons/discovery"
                                         + "/EditRedo16.png" );
    }

    public static XAction getEditCutAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "cut",
                                         "/icons/oxygenIcons/EditCut16.png" );
    }

    public static XAction getEditCopyAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "copy",
                                         "/icons/oxygenIcons/EditCopy16.png" );
    }

    public static XAction getEditPasteAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "paste",
                                         "/icons/oxygenIcons/EditPaste16.png" );
    }

    public static XAction getEditCancelPasteAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "cancelPaste",
                                         "/icons/ahaSoft/Cancel16.png" );
    }

    public static XAction getEditDeleteAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "delete",
                                         "/icons/oxygenIcons/EditDelete16"
                                         + ".png" );
    }

    public static XAction getEditClearImportedGraphicsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "clearImportedGraphics",
                                         "/icons/oxygenIcons/EditClear16.png" );
    }

    public static XAction getSelectAllAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "select",
                                         "all",
                                         "/icons/deviantArt/hbons/discovery"
                                         + "/EditSelectAll16.png" );
    }

    public static XAction getEditDeselectAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "deselect",
                                         null );
    }

    public static XAction getEditReselectAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "reselect",
                                         null );
    }

    public static XAction getEditPropertiesAction() {
        // Hide if disabled, as otherwise users will see a generic Edit
        // Properties menu item, which can confuse even if disabled, as
        // generally this action will be modified for specific domain objects.
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "edit",
                                         "properties",
                                         "/icons/oxygenIcons/Edit16.png",
                                         true );
    }

    public static XAction makeAnimateChartUpdatesCheck() {
        return ActionFactory.makeCheck( BUNDLE_NAME,
                                        "view",
                                        "animateChartUpdates",
                                        null,
                                        true );
    }

    public static XAction getResetAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "settings",
                                         "reset",
                                         null );
    }

    public static XActionGroup getBackgroundColorChoiceGroup(
            final BackgroundColorChoices backgroundColorChoices ) {
        final Collection< Action > backgroundColorChoiceCollection
                = backgroundColorChoices.getBackgroundColorChoiceCollection();

        return ActionFactory.makeChoiceGroup( backgroundColorChoiceCollection,
                                              BUNDLE_NAME,
                                              "backgroundColor",
                                              "/icons/nineteenEightySeven"
                                              + "/Colour16.png" );
    }

    public static XAction getBackgroundColorBlackChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "black",
                                         "/icons/mhschmieder/Black16.png" );
    }

    public static XAction getBackgroundColorNightChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "night",
                                         "/icons/mhschmieder/Night16.png" );
    }

    public static XAction getBackgroundColorDarkCharcoalChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "darkCharcoal",
                                         "/icons/mhschmieder/DarkCharcoal16"
                                         + ".png" );
    }

    public static XAction getBackgroundColorDavysGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "davysGray",
                                         "/icons/mhschmieder/DavysGray16.png" );
    }

    public static XAction getBackgroundColorDimGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "dimGray",
                                         "/icons/mhschmieder/DimGray16.png" );
    }

    public static XAction getBackgroundColorSpanishGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "spanishGray",
                                         "/icons/mhschmieder/SpanishGray16"
                                         + ".png" );
    }

    public static XAction getBackgroundColorDarkGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "darkGray",
                                         "/icons/mhschmieder/DarkGray16.png" );
    }

    public static XAction getBackgroundColorMediumGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "mediumGray",
                                         "/icons/mhschmieder/MediumGray16"
                                         + ".png" );
    }

    public static XAction getBackgroundColorLightGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "lightGray",
                                         "/icons/mhschmieder/LightGray16.png" );
    }

    public static XAction getBackgroundColorGainsboroChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "gainsboro",
                                         "/icons/mhschmieder/Gainsboro16.png" );
    }

    public static XAction getBackgroundColorDayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "day",
                                         "/icons/mhschmieder/Day16.png" );
    }

    public static XAction getBackgroundColorWhiteSmokeChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "whiteSmoke",
                                         "/icons/mhschmieder/WhiteSmoke16"
                                         + ".png" );
    }

    public static XAction getBackgroundColorWhiteChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "white",
                                         "/icons/mhschmieder/White16.png" );
    }

    public static XAction getBackgroundColorDarkBlueGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "darkBlueGray",
                                         "/icons/mhschmieder/DarkBlueGray16"
                                         + ".png" );
    }

    public static XAction getBackgroundColorBlueGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "blueGray",
                                         "/icons/mhschmieder/BlueGray16.png" );
    }

    public static XAction getBackgroundColorLightBlueGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "lightBlueGray",
                                         "/icons/mhschmieder/LightBlueGray16"
                                         + ".png" );
    }

    public static XAction getBackgroundColorDarkSlateGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "darkSlateGray",
                                         "/icons/mhschmieder/DarkSlateGray16"
                                         + ".png" );
    }

    public static XAction getBackgroundColorSlateGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "slateGray",
                                         "/icons/mhschmieder/SlateGray16.png" );
    }

    public static XAction getBackgroundColorLightSlateGrayChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "backgroundColor",
                                         "lightSlateGray",
                                         "/icons/mhschmieder/LightSlateGray16"
                                         + ".png" );
    }

    public static XActionGroup makeWindowSizeActionGroup( final WindowSizeActions windowSizeActions,
                                                          final boolean maximumSizeSupported ) {
        final Collection< Action > windowSizeActionCollection
                = windowSizeActions.getWindowSizeActionCollection(
                maximumSizeSupported );

        return ActionFactory.makeActionGroup( windowSizeActionCollection,
                                              BUNDLE_NAME,
                                              "windowSize",
                                              "/icons/deviantArt/shlyapnikova"
                                              + "/toolbar2/FullScreen16.png" );
    }

    public static XAction makeWindowSizePreferredSizeAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "windowSize",
                                         "preferredSize",
                                         "/icons/yusukeKamiyamane/fugue"
                                         + "/ApplicationResize16.png" );
    }

    public static XAction makeWindowSizeDefaultSizeAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "windowSize",
                                         "defaultSize",
                                         "/icons/yusukeKamiyamane/fugue"
                                         + "/ApplicationResizeActual16.png" );
    }

    public static XAction makeWindowSizeMaximumSizeAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "windowSize",
                                         "maximumSize",
                                         "/icons/yusukeKamiyamane/fugue"
                                         + "/ApplicationResizeFull16.png" );
    }

    public static XActionGroup makeScrollingSensitivityChoiceGroup(
            final ScrollingSensitivityChoices scrollingSensitivityChoices ) {
        final Collection< Action > scrollingSensitivityChoiceCollection
                =
                scrollingSensitivityChoices.getScrollingSensitivityChoiceCollection();

        return ActionFactory.makeChoiceGroup(
                scrollingSensitivityChoiceCollection,
                                              BUNDLE_NAME,
                                              "scrollingSensitivity",
                                              "/icons/fatCow"
                                              + "/MouseSelectScroll16.png" );
    }

    public static XAction makeScrollingOffChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "scrollingSensitivity",
                                         "off",
                                         null );
    }

    public static XAction makeScrollingCoarseChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "scrollingSensitivity",
                                         "coarse",
                                         null );
    }

    public static XAction makeScrollingMediumChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "scrollingSensitivity",
                                         "medium",
                                         null );
    }

    public static XAction makeScrollingFineChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "scrollingSensitivity",
                                         "fine",
                                         null );
    }

    public static XAction getPredictAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                "simulation",
                "predict",
                "/icons/glyphish/Calculator16.png" );
    }

    public static XAction getClearAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                "simulation",
                "clear",
                "/icons/ahaSoft/Clear16.png" );
    }

    public static XAction getSessionLogNewAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                "sessionLog",
                "new",
                "/icons/deviantArt/dAKirby309/windows8MetroInvert/PowerRestartInvert16.png" );
    }

    public static XAction getSessionLogUpdateAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                "sessionLog",
                "update",
                "/icons/deviantArt/shlyapnikova/miniIconSet/Update16.png" );
    }

    public static XAction getLayerCreateAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                "layer",
                "create",
                null );
    }

    public static XAction getLayerDeleteAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                "layer",
                "delete",
                null );
    }

    public static XAction getCsvViewerAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "tools",
                                         "csvViewer",
                                         "/icons/led24/DocExcelCsv16.png" );
    }

    public static XActionGroup getHelpActionGroup(
            final HelpActions helpActions ) {
        final Collection< Action > helpActionCollection
                = helpActions.getHelpActionCollection();

        return ActionFactory.makeActionGroup( helpActionCollection,
                                              BUNDLE_NAME,
                                              "help",
                                              null );
    }

    public static XAction getHelpHelpAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "help",
                                         "/icons/icojam/blueberry/Help16.png" );
    }

    public static XAction getKnowledgeBaseAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "knowledgeBase",
                                         "/icons/oxygenIcons/HelpBook16.png" );
    }

    public static XAction getReleaseNotesAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "releaseNotes",
                                         "/icons/fatCow/DocumentNotes16.png" );
    }

    public static XAction getIssueTrackingAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "issueTracking",
                                         "/icons/pc/berlin/Issue16.png" );
    }

    public static XAction getReportIssueAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "reportIssue",
                                         "/icons/led24/Bug16.png" );
    }

    public static XAction getHelpSessionLogAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "sessionLog",
                                         "/icons/everaldo/EasyMobLog16.png" );
    }

    public static XAction getHelpAccountManagementAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "accountManagement",
                                         "/icons/pc/hamburg/MyAccount16.png" );
    }

    public static XAction getHelpCheckForUpdatesAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "checkForUpdates",
                                         "/icons/ahaSoft/Update16.png" );
    }

    public static XAction getHelpTeamMembersAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "teamMembers",
                                         "/icons/ahaSoft/People16.png" );
    }

    public static XAction getHelpThirdPartyLibrariesAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "thirdPartyLibraries",
                                         "/icons/pc/essen/Library16.png" );
    }

    public static XAction getHelpAboutAction( final String applicationName ) {
        final XAction helpAction = ActionFactory.makeAction( BUNDLE_NAME,
                                                             "help",
                                                             "about",
                                                             "/icons/ahaSoft"
                                                             + "/Info16.png" );

        // Modify the Menu Label to tag the Application Name.
        final String actionText = helpAction.getText();
        final String actionTextExtended = actionText + ' ' + applicationName;
        helpAction.setText( actionTextExtended );

        return helpAction;
    }

    public static XAction getHelpEulaAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "eula",
                                         "/icons/fatCow/LicenseManagement16"
                                         + ".png" );
    }

    public static XAction getViewInformationAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "help",
                                         "viewInformation",
                                         "/icons/mhschmieder/Info16.png" );
    }

    @SuppressWarnings( "nls" )
    public static XActionGroup getImportActionGroup( final ImportActions importActions,
                                                     final boolean imageGraphicsSupported,
                                                     final boolean vectorGraphicsSupported,
                                                     final boolean cadGraphicsSupported ) {
        final Collection< Action > importActionCollection
                = importActions.getImportActionCollection(
                imageGraphicsSupported,
                vectorGraphicsSupported,
                cadGraphicsSupported );

        final XActionGroup importActionGroup = ActionFactory.makeActionGroup(
                importActionCollection,
                BUNDLE_NAME,
                "import",
                "/icons/happyIconStudio/ImportBlack16.png" );

        return importActionGroup;
    }

    @SuppressWarnings( "nls" )
    public static XAction getImportCadGraphicsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "import",
                                         "cadGraphics",
                                         "/icons/fatCow/FileExtensionDwg16"
                                         + ".png" );
    }

    @SuppressWarnings( "nls" )
    public static XAction getImportRasterGraphicsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "import",
                                         "rasterGraphics",
                                         "/icons/fatCow/FileExtensionJpg16"
                                         + ".png" );
    }

    @SuppressWarnings( "nls" )
    public static XAction getImportSpreadsheetDataAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "import",
                                         "spreadsheetData",
                                         "/icons/led24/PageWhiteExcel16.png" );
    }

    @SuppressWarnings( "nls" )
    public static XAction getImportTableDataAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "import",
                                         "tableData",
                                         "/icons/led24/DocExcelCsv16.png" );
    }

    public static XAction getImportVectorGraphicsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "import",
                                         "vectorGraphics",
                                         "/icons/oxygenIcons/SvgMimeType16"
                                         + ".png" );
    }

    public static XAction getLayerManagerAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "settings",
                                         "layerManager",
                                         "/icons/ahaSoft/Layers16.png" );
    }

    public static XActionGroup getLoadActionGroup( final LoadActions loadActions ) {
        final Collection< Action > loadActionCollection
                = loadActions.getLoadActionCollection();

        return ActionFactory.makeActionGroup( loadActionCollection,
                                              BUNDLE_NAME,
                                              "load",
                                              "/icons/everaldo/FileImport16"
                                              + ".png" );
    }

    public static XAction getLoadProjectSettingsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "load",
                                         "projectSettings",
                                         "/icons/fatCow/Cog16.png" );
    }

    public static XAction getMeasurementUnitsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "settings",
                                         "measurementUnits",
                                         "/icons/led24/RulerCorner16.png" );
    }

    public static XAction getPanToolChoice() {
        return getMouseToolChoice( "panTool",
                                   "/icons/happyIconStudio"
                                   + "/CursorDragArrowBlack16.png" );
    }

    public static XAction getMouseToolChoice( final String itemName,
                                              final String jarRelativeIconFilename ) {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "mouseTools",
                                         itemName,
                                         jarRelativeIconFilename );
    }

    public static XAction getSelectToolChoice() {
        return getMouseToolChoice( "selectTool",
                                   "/icons/happyIconStudio/CursorArrowBlack16"
                                   + ".png" );
    }

    public static XAction getRotateToolChoice( ) {
        return getMouseToolChoice( "rotateTool",
                                   "/icons/everaldo/RotateCWLight16.png" );
    }

    public static XAction getZoomToolChoice( ) {
        return getMouseToolChoice( "zoomTool",
                                   "/icons/mhschmieder/ZoomTool16.png" );
    }

    public static XAction getLineToolChoice( ) {
        return getMouseToolChoice( "lineTool",
                                   "/icons/yusukeKamiyamane/fugue"
                                   + "/LayerShapeLine16.png" );
    }

    public static XAction getPageSetupAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         "pageSetup",
                                         "/icons/yusukeKamiyamane/diagone"
                                         + "/Setup16.png" );
    }

    public static XAction getPrintAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "file",
                                         "print",
                                         "/icons/everaldo/FilePrint16.png" );
    }

    public static XAction getProjectReportAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "tools",
                                         "projectReport",
                                         "/icons/ahaSoft/Report16.png" );
    }

    public static XActionGroup getSettingsActionGroup( final SettingsActions settingsActions,
                                                       final boolean maximumSizeSupported ) {
        final Collection< Action > settingsActionCollection
                = settingsActions.getSettingsActionCollection(
                maximumSizeSupported );

        final XActionGroup settingsActionGroup = ActionFactory.makeActionGroup(
                settingsActionCollection,
                BUNDLE_NAME,
                "settings",
                null );

        return settingsActionGroup;
    }

    public static XAction getSettingsGesturesCheck() {
        return ActionFactory.makeCheck( BUNDLE_NAME,
                                        "settings",
                                        "gestures",
                                        null );
    }

    public static XActionGroup getPredictActionGroup(
            final PredictActions predictActions ) {
        final Collection< Action > predictActionCollection
                = predictActions.getPredictActionCollection();

        return ActionFactory.makeActionGroup( predictActionCollection,
                                              BUNDLE_NAME,
                                              "simulation",
                                              null );
    }

    public static XAction getTestClearPreferencesAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "test",
                                         "clearPreferences",
                                         "/icons/oxygenIcons/EditClearList16"
                                         + ".png" );
    }

    @SuppressWarnings( "nls" )
    public static XAction getTestGraphicsImportLoggingCheck() {
        return ActionFactory.makeCheck( BUNDLE_NAME,
                                        "test",
                                        "graphicsImportLogging",
                                        "/icons/fatCow/FileExtensionLog16"
                                        + ".png" );
    }

    public static XAction getTestSaveServerRequestAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "test",
                                         "saveServerRequest",
                                         null );
    }

    public static XAction getTestSaveServerResponseAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "test",
                                         "saveServerResponse",
                                         null );
    }

    public static XAction getTestSvgViewerAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "test",
                                         "svgViewer",
                                         "/icons/oxygenIcons/SvgMimeType16"
                                         + ".png" );
    }

    public static XActionGroup getToolsActionGroup( final ToolsActions toolsActions ) {
        final Collection< Action > toolsActionCollection
                = toolsActions.getToolsActionCollection();

        return ActionFactory.makeActionGroup( toolsActionCollection,
                                              BUNDLE_NAME,
                                              "tools",
                                              null );
    }

    public static XAction getTooltipOptionsAction() {
        return ActionFactory.makeToggle( BUNDLE_NAME,
                                         "settings",
                                         "tooltipOptions",
                                         "/icons/yusukeKamiyamane/fugue"
                                         + "/TooltipArrow16.png" );
    }

    public static XAction getViewImportedGraphicsOpacityAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "view",
                                         "importedGraphicsOpacity",
                                         "/icons/ahaSoft/TransparentColor16"
                                         + ".png" );
    }

    @SuppressWarnings( "nls" )
    public static XAction getViewRefreshAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "view",
                                         "refresh",
                                         "/icons/deviantArt/dAKirby309"
                                         + "/windows8MetroInvert"
                                         + "/PowerRestartInvert16.png" );
    }

    @SuppressWarnings( "nls" )
    public static XAction getViewResetAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "view",
                                         "reset",
                                         "/icons/nineteenEightySeven"
                                         + "/FormReset16.png" );
    }

    @SuppressWarnings( "nls" )
    public static XAction getViewShowAxisZeroLinesCheck() {
        return ActionFactory.makeCheck( BUNDLE_NAME,
                                        "view",
                                        "showAxisZeroLines",
                                        "/icons/yusukeKamiyamane/fugue"
                                        + "/BorderInside16.png" );
    }

    @SuppressWarnings( "nls" )
    public static XAction getViewShowCursorCoordinatesCheck() {
        return ActionFactory.makeCheck( BUNDLE_NAME,
                                        "view",
                                        "showCursorCoordinates",
                                        "/icons/damieng/MapCursor16.png" );
    }

    public static XAction getViewShowImportedGraphicsCheck() {
        return ActionFactory.makeCheck( BUNDLE_NAME,
                                        "view",
                                        "showImportedGraphics",
                                        "/icons/deviantArt/shlyapnikova"
                                        + "/blueprint/Blueprint16.png" );
    }

    public static XAction getViewZoomInAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "view",
                                         "zoomIn",
                                         "/icons/mhschmieder/ZoomInSmall16"
                                         + ".png" );
    }

    public static XAction getViewZoomOutAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "view",
                                         "zoomOut",
                                         "/icons/mhschmieder/ZoomOutSmall16"
                                         + ".png" );
    }

    public static XAction getStopPlaybackAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "simulation",
                                         "stopPlayback",
                                         "/icons/mhschmieder/Stop16.png" );
    }

    public static XAction getPlaySimulationAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "simulation",
                                         "playSimulation",
                                         "/icons/mhschmieder/Play16.png" );
    }

    public static XAction getClearAllOverlaysAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "overlays",
                                         "clearOverlays",
                                         "/icons/ahaSoft/Clear16.png" );
    }

    public static XAction getSaveImageAsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "view",
                                         "saveImageAs",
                                         "/icons/glyphish/Camera16.png" );
    }

    public static XAction getBatchRunAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "simulation",
                                         "batchRun",
                                         "/icons/yusukeKamiyamane/fugue"
                                         + "/ArrowRepeat16.png" );
    }

    public static XAction getViewDrawingLimitsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "view",
                                         "drawingLimits",
                                         "/icons/led24/RulerCrop16.png" );
    }

    public static XAction getViewZoomToDrawingLimitsAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "view",
                                         "zoomToDrawingLimits",
                                         "/icons/everaldo/ViewMagFit16.png" );
    }

    @SuppressWarnings( "nls" )
    public static XAction getViewZoomToReferencePlaneAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "view",
                                         "zoomToReferencePlane",
                                         "/icons/everaldo"
                                         + "/ViewMagToReference16.png" );
    }

    public static XAction getShowAWeightedSplValuesCheck( ) {
        return ActionFactory.makeCheck( BUNDLE_NAME,
                                        "view",
                                        "showAWeightedSplValues",
                                        null,
                                        true );
    }

    public static XActionGroup getSplPaletteChoiceGroup(
            final SplPaletteChoices splPaletteChoices ) {
        final Collection< Action > splPaletteChoiceCollection
                = splPaletteChoices.getSplPaletteChoiceCollection();

        final XActionGroup splPaletteChoiceGroup
                = ActionFactory.makeChoiceGroup( splPaletteChoiceCollection,
                                                 BUNDLE_NAME,
                                                 "splPalette",
                                                 "/icons/led24/Palette16.png" );

        return splPaletteChoiceGroup;
    }

    public static XAction getSplPaletteColor1dbChoice( ) {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "splPalette",
                                         "color1db",
                                         null,
                                         true );
    }

    public static XAction getSplPaletteColor2dbChoice( ) {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "splPalette",
                                         "color2db",
                                         null,
                                         true );
    }

    public static XAction getSplPaletteColor3dbChoice( ) {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "splPalette",
                                         "color3db",
                                         null,
                                         true );
    }

    public static XAction getSplPaletteColors256Choice( ) {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "splPalette",
                                         "colors256",
                                         "/icons/ahaSoft/256Colors16.png",
                                         true );
    }

    public static XAction getSplPaletteColors64Choice( ) {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "splPalette",
                                         "colors64",
                                         "/icons/ahaSoft/16Colors16.png",
                                         true );
    }

    public static XAction getSettingsSplRangeAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "settings",
                                         "splRange",
                                         "/icons/mhschmieder/JetPalette16"
                                         + ".png" );
    }

    public static XAction getTestDitheringAmountAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "test",
                                         "ditheringAmount",
                                         "/icons/yusukeKamiyamane/fugue"
                                         + "/ImageBlur16.png" );
    }

    public static XAction getSmoothingNarrowChoice() {
        return getSmoothingChoice( "narrow" );
    }

    public static XAction getSmoothingChoice( final String itemName ) {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "smoothing",
                                         itemName,
                                         null,
                                         true );
    }

    public static XAction getSmoothingSixthOctaveChoice() {
        return getSmoothingChoice( "sixthOctave" );
    }

    public static XAction getSmoothingThirdOctaveChoice() {
        return getSmoothingChoice( "thirdOctave" );
    }

    public static XAction getDiv1DbChoice() {
        return getDivChoice( "div1db" );
    }

    public static XAction getDivChoice( final String itemName ) {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "verticalZoom",
                                         itemName,
                                         null,
                                         true );
    }

    public static XAction getDiv2DbChoice() {
        return getDivChoice( "div2db" );
    }

    public static XAction getDiv3DbChoice() {
        return getDivChoice( "div3db" );
    }

    public static XAction getDiv6DbChoice() {
        return getDivChoice( "div6db" );
    }

    public static XAction getDiv10DbChoice() {
        return getDivChoice( "div10db" );
    }

    public static XAction getDiv12DbChoice() {
        return getDivChoice( "div12db" );
    }

    public static XAction getDiv15DbChoice() {
        return getDivChoice( "div15db" );
    }

    public static XAction getDiv20DbChoice() {
        return getDivChoice( "div20db" );
    }

    public static XAction getDiv30DbChoice() {
        return getDivChoice( "div30db" );
    }

    public static XAction getHorizontalZoom7msChoice() {
        return getHorizontalZoomChoice( "7ms" );
    }

    public static XAction getHorizontalZoomChoice( final String itemName ) {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "horizontalZoom",
                                         itemName,
                                         null,
                                         true );
    }

    public static XAction getHorizontalZoom14msChoice() {
        return getHorizontalZoomChoice( "14ms" );
    }

    public static XAction getHorizontalZoom28msChoice() {
        return getHorizontalZoomChoice( "28ms" );
    }

    public static XAction getHorizontalZoom56msChoice() {
        return getHorizontalZoomChoice( "56ms" );
    }

    public static XAction getHorizontalZoom70msChoice() {
        return getHorizontalZoomChoice( "70ms" );
    }

    public static XAction getHorizontalZoom112msChoice() {
        return getHorizontalZoomChoice( "112ms" );
    }

    public static XAction getHorizontalZoom140msChoice() {
        return getHorizontalZoomChoice( "140ms" );
    }

    public static XAction getHorizontalZoom280msChoice() {
        return getHorizontalZoomChoice( "280ms" );
    }

    public static XAction getHorizontalZoom560msChoice() {
        return getHorizontalZoomChoice( "560ms" );
    }

    public static XAction getHorizontalZoom1120msChoice() {
        return getHorizontalZoomChoice( "1120ms" );
    }

    public static XAction getZoomFullFrequencyRangeChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "horizontalZoom",
                                         "fullFrequencyRange",
                                         null,
                                         true );
    }

    public static XAction getZoomLowFrequencyRangeChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "horizontalZoom",
                                         "lowFrequency",
                                         null,
                                         true );
    }

    public static XAction getZoomLowMidFrequencyRangeChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "horizontalZoom",
                                         "lowMidFrequency",
                                         null,
                                         true );
    }

    public static XAction getZoomMidFrequencyRangeChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "horizontalZoom",
                                         "midFrequency",
                                         null,
                                         true );
    }

    public static XAction getZoomMidHighFrequencyRangeChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "horizontalZoom",
                                         "midHighFrequency",
                                         null,
                                         true );
    }

    public static XAction getZoomHighFrequencyRangeChoice() {
        return ActionFactory.makeChoice( BUNDLE_NAME,
                                         "horizontalZoom",
                                         "highFrequency",
                                         null,
                                         true );
    }

    public static XAction getNaturalEnvironmentAction() {
        return ActionFactory.makeAction( BUNDLE_NAME,
                                         "settings",
                                         "naturalEnvironment",
                                         "/icons/mhschmieder"
                                         + "/TemperatureCelsius16.png" );
    }

    public static XAction getUseAirAttenuationAction() {
        return ActionFactory.makeCheck( BUNDLE_NAME,
                                        "settings",
                                        "useAirAttenuation",
                                        null );
    }

    public static XAction getProcessorInvertedCheck() {
        return ActionFactory.makeCheck( BUNDLE_NAME,
                                        "view",
                                        "processorInverted",
                                        "/icons/yusukeKamiyamane/Function16"
                                        + ".png",
                                        true );
    }
}
