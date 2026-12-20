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

import com.mhschmieder.fxcontrols.action.LayerManagerActions;
import com.mhschmieder.jcommons.util.ClientProperties;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public final class LayerPropertiesToolBar extends PredictToolBar {

    // Declare all the Tool Bar Nodes.
    public LayerPropertiesButtons layerPropertiesButtons;

    // Default constructor.
    public LayerPropertiesToolBar( final LayerManagerActions layerManagerActions,
                                   final ClientProperties pClientProperties ) {
        // Always call the superclass constructor first!
        super( layerManagerActions.predictActions,
               false,
               null,
               pClientProperties );

        try {
            initToolBar( layerManagerActions, pClientProperties );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    // Initialize the JavaFX components in this GUI sub-hierarchy.
    private void initToolBar( final LayerManagerActions layerManagerActions,
                              final ClientProperties pClientProperties ) {
        // Make the Nodes for the Tool Bar.
        layerPropertiesButtons = new LayerPropertiesButtons(
                layerManagerActions.layerPropertiesActions );

        // Add some spacers to separate logical groupings.
        // NOTE: We force the Layer Control Buttons to right-justify, and to
        //  stay right-justified if the window width changes, by using a spacer.
        final Region spacer = new Region();
        HBox.setHgrow( spacer, Priority.ALWAYS );

        // Add all the Nodes to the Tool Bar.
        // NOTE: At this point, the parent class has made and added its buttons.
        final ObservableList< Node > toolbarNodes = getItems();
        toolbarNodes.addAll( spacer,
                             layerPropertiesButtons.layerCreateButton,
                             layerPropertiesButtons.layerDeleteButton );
    }

    public void setLayerDeleteEnabled( final boolean layerDeleteEnabled ) {
        // Forward this method to the Layer Control Button Group.
        layerPropertiesButtons.setLayerDeleteEnabled( layerDeleteEnabled );
    }
}
