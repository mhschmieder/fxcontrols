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

import org.controlsfx.control.action.Action;

import java.util.Arrays;
import java.util.Collection;

import javafx.scene.paint.Color;

/**
 * This is a struct-like container for actions used by Natural Environment.
 */
public final class NaturalEnvironmentActions extends DefaultActions {

    private final boolean vectorGraphicsSupported;
    public FileActions fileActions;
    public SettingsActions settingsActions;
    public PredictActions predictActions;
    public XAction useAirAttenuationAction;

    public NaturalEnvironmentActions(
            final boolean pVectorGraphicsSupported ) {
        // Always call the superclass constructor first!
        super( "Reset Natural Environment to Default Values" );

        vectorGraphicsSupported = pVectorGraphicsSupported;

        fileActions = new FileActions();
        settingsActions = new SettingsActions();
        predictActions = new PredictActions();

        useAirAttenuationAction
                = LabeledActionFactory.getUseAirAttenuationAction();
    }

    public Collection< Action > getBackgroundColorChoiceCollection() {
        // Forward this method to the Settings actions container.
        return settingsActions.getBackgroundColorChoiceCollection();
    }

    public Collection< Action > getExportActionCollection() {
        // Forward this method to the File actions container.
        return fileActions.getExportActionCollection(
                true, false );
    }

    public Collection< Action > getFileActionCollection(
            ) {
        // Forward this method to the File actions container.
        // TODO: Enable standard Vector Graphics Export for XT.
        return fileActions.getFileActionCollection( vectorGraphicsSupported,
                false );
    }

    public Collection< Action > getNaturalEnvironmentMenuBarActionCollection() {
        // TODO: Enable standard Vector Graphics Export for XT.
        final XActionGroup fileActionGroup
                = LabeledActionFactory.getFileActionGroup( fileActions,
                        vectorGraphicsSupported,
                        false );

        final XActionGroup settingsActionGroup
                = LabeledActionFactory.getSettingsActionGroup( settingsActions,
                        true );

        final XActionGroup predictActionGroup
                = LabeledActionFactory.getPredictActionGroup( predictActions );

        final Collection< Action > naturalEnvironmentMenuBarActionCollection
                = Arrays.asList( fileActionGroup,
                                 settingsActionGroup,
                                 predictActionGroup );

        return naturalEnvironmentMenuBarActionCollection;
    }

    public String getSelectedBackgroundColorName() {
        // Forward this method to the Settings actions container.
        return settingsActions.getSelectedBackgroundColorName();
    }

    public Collection< Action > getSettingsActionCollection(
            ) {
        // Forward this method to the File actions container.
        return settingsActions.getSettingsActionCollection( true );
    }

    public Collection< Action > getPredictActionCollection(
            ) {
        // Forward this method to the Predict actions container.
        return predictActions.getPredictActionCollection();
    }

    public Collection< Action > getWindowSizeActionCollection() {
        // Forward this method to the Settings actions container.
        return settingsActions.getWindowSizeActionCollection(
                true );
    }

    public boolean isUseAirAttenuation() {
        return useAirAttenuationAction.isSelected();
    }

    public void setUseAirAttenuation( final boolean useAirAttenuation ) {
        useAirAttenuationAction.setSelected( useAirAttenuation );
    }

    public Color selectBackgroundColor( final String backgroundColorName ) {
        // Forward this method to the Settings actions container.
        return settingsActions.selectBackgroundColor( backgroundColorName );
    }
}
