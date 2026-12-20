/*
 * MIT License
 *
 * Copyright (c) 2020, 2026 Mark Schmieder. All rights reserved.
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

import com.mhschmieder.fxcontrols.action.SessionLogActions;
import com.mhschmieder.jcommons.util.ClientProperties;

import javafx.scene.control.ToolBar;
import javafx.scene.layout.Region;

public final class SessionLogViewerToolBar extends ToolBar {

    // Declare all the Tool Bar components.
    public FileActionButtons fileActionButtons;
    public TextFormattingButtons textFormattingButtons;
    public SessionLogButtons sessionLogButtons;

    // Default constructor
    public SessionLogViewerToolBar( final SessionLogActions sessionLogActions,
                                    final ClientProperties pClientProperties ) {
        // Always call the superclass constructor first!
        super();

        try {
            initToolBar( sessionLogActions,
                         pClientProperties );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    private void initToolBar( final SessionLogActions sessionLogActions,
                              final ClientProperties pClientProperties ) {
        // Make the Nodes for the Tool Bar.
        fileActionButtons = new FileActionButtons( pClientProperties );
        textFormattingButtons = new TextFormattingButtons();
        sessionLogButtons = new SessionLogButtons( sessionLogActions );

        // Add some spacers to separate logical groupings.
        final int spacerWidth = 40;
        final Region spacer1 = new Region();
        spacer1.setPrefWidth( spacerWidth );
        final Region spacer2 = new Region();
        spacer2.setPrefWidth( spacerWidth );

        // Add all the Nodes to the Tool Bar.
        getItems().addAll( fileActionButtons._fileExportSessionLogButton,
                           fileActionButtons._filePageSetupButton,
                           fileActionButtons._filePrintButton,
                           spacer1,
                           textFormattingButtons._wrapTextButton,
                           spacer2,
                           sessionLogButtons.sessionLogNewButton,
                           sessionLogButtons.sessionLogUpdateButton );
    }
}
