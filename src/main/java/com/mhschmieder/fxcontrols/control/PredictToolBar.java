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

import com.mhschmieder.fxcontrols.action.PredictActions;
import com.mhschmieder.fxcontrols.action.XAction;
import com.mhschmieder.jcommons.util.ClientProperties;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class PredictToolBar extends ToolBar {

    // Declare all the Tool Bar Nodes.
    public PredictButtons predictButtons;
    public Button resetButton;

    // Default constructor.
    public PredictToolBar( final PredictActions predictActions,
                           final boolean hasOptionalCheckBox,
                           final XAction resetAction,
                           final ClientProperties pClientProperties ) {
        // Always call the superclass constructor first!
        super();

        try {
            initToolBar( hasOptionalCheckBox,
                         predictActions,
                         resetAction,
                         pClientProperties );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    // Initialize the JavaFX components in this GUI sub-hierarchy.
    private void initToolBar( final boolean hasOptionalCheckBox,
                              final PredictActions predictActions,
                              final XAction resetAction,
                              final ClientProperties pClientProperties ) {
        // Make the Nodes for the Tool Bar.
        predictButtons = new PredictButtons( predictActions,
                                             pClientProperties );

        // Add all the Nodes to the Tool Bar.
        final ObservableList< Node > toolbarNodes = getItems();
        toolbarNodes.addAll( predictButtons.predictButton,
                             predictButtons.clearButton );

        // If there should be a custom Check Box, call the overridable method.
        if ( hasOptionalCheckBox ) {
            addOptionalCheckBox( toolbarNodes );
        }

        // If provided, add a button for the Reset Action.
        if ( resetAction != null ) {
            addResetButton( resetAction, toolbarNodes, pClientProperties );
        }
    }

    /**
     * Adds an optional Check Box between the Predict Buttons and Reset Button.
     * <p>
     * NOTE: As optional check boxes are rarer than the need for a Reset Button,
     *  this method is a no-op unless overridden by a subclass.
     * </p>
     */
    protected void addOptionalCheckBox(
            final ObservableList< Node > toolbarNodes ) {}

    private void addResetButton( final XAction resetAction,
                                 final ObservableList< Node > toolbarNodes,
                                 final ClientProperties pClientProperties) {
        // Make the Reset Button from the provided Reset Action.
        resetButton = LabeledControlFactory.getResetButton(
                pClientProperties,
                resetAction );

        // Add a spacer to separate logical groupings. This forces the Reset
        //  Button to right-justify, even if window width changes.
        final Region spacer = new Region();
        HBox.setHgrow( spacer, Priority.ALWAYS );

        // Add the Reset Button to the existing Tool Bar via its node list.
        toolbarNodes.addAll( spacer, resetButton );
    }
}
