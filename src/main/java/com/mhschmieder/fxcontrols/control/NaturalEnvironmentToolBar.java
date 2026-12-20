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

import com.mhschmieder.fxcontrols.action.NaturalEnvironmentActions;
import com.mhschmieder.jcommons.util.ClientProperties;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.Region;

/**
 * This class implemented the main Tool Bar for Natural Environment.
 */
public final class NaturalEnvironmentToolBar extends PredictToolBar {

    // Declare tool bar buttons for shortcuts, etc.
    public CheckBox useAirAttenuationCheckBox;

    // Default constructor
    public NaturalEnvironmentToolBar(
            final NaturalEnvironmentActions naturalEnvironmentActions,
            final ClientProperties pClientProperties ) {
        // NOTE: We make the Air Attenuation Check Box immediately so that the
        //  Optional Check Box method in the superclass doesn't need reference.
        useAirAttenuationCheckBox
                = LabeledControlFactory.getUseAirAttenuationCheckBox(
                pClientProperties,
                naturalEnvironmentActions.useAirAttenuationAction );

        // Always call the superclass constructor first!
        super( naturalEnvironmentActions.predictActions,
               true,
               naturalEnvironmentActions.resetAction,
               pClientProperties );
    }

    /**
     * Adds the custom Air Attenuation check box between the Predict Buttons and
     * Reset Button.
     * <p>
     * NOTE: As optional check boxes are rarer than the need for a Reset Button,
     *  this method is overridden by this subclass so that a domain-named Check
     *  Box can be accessed by downstream clients and lead to clearer code.
     */
    @Override
    protected void addOptionalCheckBox(
            final ObservableList< Node > toolbarNodes ) {
        // Add a spacer to separate logical groupings between the standard
        // Predict Buttons and the Reset Button, even if window width changes.
        final Region spacer = new Region();

        // Add the Air Attenuation Check Box to the existing Tool Bar via its
        // node list, along with the spacer.
        toolbarNodes.addAll( spacer, resetButton );
    }
}
