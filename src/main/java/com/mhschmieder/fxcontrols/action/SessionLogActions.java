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
package com.mhschmieder.fxcontrols.action;

import com.mhschmieder.jcommons.util.ClientProperties;
import org.controlsfx.control.action.Action;

import java.util.ArrayList;
import java.util.Collection;

/**
 * This is a container for related actions that restart or update a Session Log
 * or other pertinent functionality.
 */
public class SessionLogActions {

    public XAction sessionLogNewAction;
    public XAction sessionLogUpdateAction;

    public SessionLogActions( final ClientProperties pClientProperties ) {
        sessionLogNewAction = LabeledActionFactory.getSessionLogNewAction(
                pClientProperties );
        sessionLogUpdateAction = LabeledActionFactory.getSessionLogUpdateAction(
                pClientProperties );
    }

    // NOTE: This method is not final, so that it can be derived for additions.
    public Collection< Action > getSessionLogActionCollection(
            final ClientProperties pClientProperties ) {
        final Collection< Action > sessionLogCollection
                = new ArrayList<>( 2 );

        sessionLogCollection.add( sessionLogNewAction );
        sessionLogCollection.add( sessionLogUpdateAction );

        return sessionLogCollection;
    }
}
