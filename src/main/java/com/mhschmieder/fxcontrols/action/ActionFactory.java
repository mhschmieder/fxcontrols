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

import com.mhschmieder.fxcontrols.control.ControlUtilities;
import com.mhschmieder.fxgraphics.image.ImageUtilities;
import com.mhschmieder.jcommons.util.ClientProperties;
import com.mhschmieder.jcommons.util.SystemType;
import com.mhschmieder.jcontrols.control.ButtonUtilities;
import org.controlsfx.control.action.Action;
import org.controlsfx.control.action.ActionGroup;

import java.util.Collection;
import java.util.ResourceBundle;

import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;

/**
 * This is a utility class for dealing with common attributes of actions.
 */
public final class ActionFactory {

    /**
     * The default constructor is disabled, as this is a static utilities
     * class.
     */
    private ActionFactory() {
    }

    public static XAction makeAction( final String bundleName,
                                      final String groupName,
                                      final String itemName,
                                      final String jarRelativeIconFilename ) {
        return makeAction( ActionVerb.DO,
                           bundleName,
                           groupName,
                           itemName,
                           jarRelativeIconFilename );
    }

    private static XAction makeAction( final ActionVerb actionVerb,
                                       final String bundleName,
                                       final String groupName,
                                       final String itemName,
                                       final String jarRelativeIconFilename ) {
        return makeAction( actionVerb,
                           bundleName,
                           groupName,
                           itemName,
                           jarRelativeIconFilename,
                           false );
    }

    private static XAction makeAction( final ActionVerb actionVerb,
                                       final String bundleName,
                                       final String groupName,
                                       final String itemName,
                                       final String jarRelativeIconFilename,
                                       final boolean hideIfDisabled ) {
        final XAction action = new XAction( actionVerb );

        // Set the menu item attributes from the resource bundle.
        applyActionAttributes( action,
                               bundleName,
                               groupName,
                               itemName,
                               jarRelativeIconFilename );

        // To simplify constructors, for now we set this later if non-default.
        action.setHideIfDisabled( hideIfDisabled );

        return action;
    }

    public static void applyActionAttributes(
            final Action action,
            final String bundleName,
            final String groupName,
            final String itemName,
            final String jarRelativeIconFilename ) {
        // Apply the common action attributes first.
        applyActionAttributes( action,
                               bundleName,
                               groupName,
                               itemName );

        // Set the action's associated graphic, with or without an icon
        // reference, using direct loading as we trust the icon dimensions.
        if ( ( jarRelativeIconFilename != null )
             && !jarRelativeIconFilename.isBlank() ) {
            final ImageView actionGraphic = ImageUtilities.createIcon(
                    jarRelativeIconFilename );
            action.setGraphic( actionGraphic );
        }
    }

    public static void applyActionAttributes( final Action action,
                                              final String bundleName,
                                              final String groupName,
                                              final String itemName ) {
        // Get the action's label from the resource bundle, if applicable.
        final String menuItemLabel = ControlUtilities.getLabeledControlLabel(
                bundleName,
                groupName,
                itemName,
                true );

        if ( ( menuItemLabel != null ) && !menuItemLabel.isBlank() ) {
            // Set the standard action label, with the adjusted mnemonic.
            action.setText( menuItemLabel );

            // Set the action's accelerator, if it exists.
            setActionAccelerator( action,
                                  groupName,
                                  itemName,
                                  bundleName );

            // Set the action's long text (used as tool tip), if it exists.
            setActionLongText( action,
                               groupName,
                               itemName,
                               bundleName );
        }
    }

    // If an accelerator is assigned, set it by platform.
    public static void setActionAccelerator( final Action action,
                                             final String groupName,
                                             final String itemName,
                                             final String bundleName ) {
        // Fail-safe check to avoid unnecessary null pointer exceptions.
        if ( action == null ) {
            return;
        }

        final ResourceBundle resourceBundle = ResourceBundle.getBundle(
                bundleName );

        // If an accelerator is assigned, get it from a resource bundle.
        final KeyCombination acceleratorKeyCombination
                = makeAcceleratorKeyCombination( groupName,
                                                 itemName,
                                                 resourceBundle );
        if ( acceleratorKeyCombination != null ) {
            action.setAccelerator( acceleratorKeyCombination );
        }
    }

    // If an accelerator is assigned, get it from a resource bundle.
    public static KeyCombination makeAcceleratorKeyCombination(
            final String groupName,
            final String itemName,
            final ResourceBundle resourceBundle ) {
        // There must always be both a group name and an item name for each
        // action, in order to find its accelerator from the resource bundle.
        if ( ( groupName == null ) || groupName.isEmpty()
             || ( itemName == null ) || itemName.isEmpty() ) {
            return null;
        }

        // Composite the action name from the group and item names.
        final String actionName = groupName + '.' + itemName;

        // Generate the resource lookup key for the action accelerator.
        final String resourceKey = actionName + ".accelerator" + (
                ( ClientProperties.getSystemType() == SystemType.MACOS )
                ? ".mac"
                : "" );

        try {
            // NOTE: Not all actions have Accelerators, so we have to check
            //  first to see if one is present, to avoid unnecessary exceptions.
            if ( !resourceBundle.containsKey( resourceKey ) ) {
                return null;
            }

            String acceleratorText = resourceBundle.getString( resourceKey );
            acceleratorText = acceleratorText.replace(
                    "alt", "Alt" );
            acceleratorText = acceleratorText.replace(
                    "control", "Ctrl" );
            acceleratorText = acceleratorText.replace(
                    "meta", "Meta" );
            acceleratorText = acceleratorText.replace(
                    "shift", "Shift" );
            acceleratorText = acceleratorText.replace(
                    " ", "+" );

            return KeyCombination.keyCombination( acceleratorText );
        }
        catch ( final Exception e ) {
            // NOTE: It is OK to be missing an Accelerator, but as we first
            // check for a key entry, this exception indicates a structural
            // problem that shouldn't be allowed to confuse the end users, but
            // which might benefit the developers or indicate file corruption.
            return null;
        }
    }

    // If long text (used as tool tip) is assigned, set it.
    public static void setActionLongText( final Action action,
                                          final String groupName,
                                          final String itemName,
                                          final String bundleName ) {
        // Fail-safe check to avoid unnecessary null pointer exceptions.
        if ( action == null ) {
            return;
        }

        final ResourceBundle resourceBundle = ResourceBundle.getBundle(
                bundleName );

        // If long text is assigned, get it from a resource bundle.
        final String longText = ButtonUtilities.getButtonToolTipText(
                groupName,
                itemName,
                resourceBundle );
        if ( ( longText != null ) && !longText.trim().isEmpty() ) {
            action.setLongText( longText );
        }
    }

    public static XAction makeAction( final String bundleName,
                                      final String groupName,
                                      final String itemName,
                                      final String jarRelativeIconFilename,
                                      final boolean hideIfDisabled ) {
        return makeAction( ActionVerb.DO,
                           bundleName,
                           groupName,
                           itemName,
                           jarRelativeIconFilename,
                           hideIfDisabled );
    }

    public static XActionGroup makeActionGroup(
            final Collection< Action > actions,
            final String bundleName,
            final String groupName,
            final String jarRelativeIconFilename ) {
        return makeActionGroup( actions,
                                bundleName,
                                groupName,
                                jarRelativeIconFilename,
                                false );
    }

    public static XActionGroup makeActionGroup(
            final Collection< Action > actions,
            final String bundleName,
            final String groupName,
            final String jarRelativeIconFilename,
            final boolean hideIfDisabled ) {
        return makeActionGroup( actions,
                                false,
                                bundleName,
                                groupName,
                                jarRelativeIconFilename,
                                hideIfDisabled );
    }

    private static XActionGroup makeActionGroup(
            final Collection< Action > actions,
            final boolean choiceGroup,
            final String bundleName,
            final String groupName,
            final String jarRelativeIconFilename,
            final boolean hideIfDisabled ) {
        final XActionGroup actionGroup = new XActionGroup( "",
                                                           actions,
                                                           choiceGroup );

        // Set the menu attributes from the resource bundle.
        applyActionGroupAttributes( actionGroup,
                                    bundleName,
                                    groupName,
                                    jarRelativeIconFilename );

        // To simplify constructors, for now we set this later if non-default.
        actionGroup.setHideIfDisabled( hideIfDisabled );

        return actionGroup;
    }

    public static void applyActionGroupAttributes(
            final ActionGroup actionGroup,
            final String bundleName,
            final String groupName,
            final String jarRelativeIconFilename ) {
        applyActionAttributes( actionGroup,
                               bundleName,
                               groupName,
                               null,
                               jarRelativeIconFilename );
    }

    public static XAction makeCheck( final String bundleName,
                                     final String groupName,
                                     final String itemName,
                                     final String jarRelativeIconFilename ) {
        return makeAction( ActionVerb.CHECK,
                           bundleName,
                           groupName,
                           itemName,
                           jarRelativeIconFilename );
    }

    public static XAction makeCheck( final String bundleName,
                                     final String groupName,
                                     final String itemName,
                                     final String jarRelativeIconFilename,
                                     final boolean hideIfDisabled ) {
        return makeAction( ActionVerb.CHECK,
                           bundleName,
                           groupName,
                           itemName,
                           jarRelativeIconFilename,
                           hideIfDisabled );
    }

    // NOTE: This is also a stand-in for now, for toggle groups, as ControlsFX
    // supports annotation hints for CheckMenuItem but not for RadioMenuItem.
    public static XAction makeChoice( final String bundleName,
                                      final String groupName,
                                      final String itemName,
                                      final String jarRelativeIconFilename ) {
        return makeAction( ActionVerb.CHOOSE,
                           bundleName,
                           groupName,
                           itemName,
                           jarRelativeIconFilename );
    }

    // NOTE: This is also a stand-in for now, for toggle groups, as ControlsFX
    // supports annotation hints for CheckMenuItem but not for RadioMenuItem.
    public static XAction makeChoice( final String bundleName,
                                      final String groupName,
                                      final String itemName,
                                      final String jarRelativeIconFilename,
                                      final boolean hideIfDisabled ) {
        return makeAction( ActionVerb.CHOOSE,
                           bundleName,
                           groupName,
                           itemName,
                           jarRelativeIconFilename,
                           hideIfDisabled );
    }

    public static XActionGroup makeChoiceGroup(
            final Collection< Action > choices,
            final String bundleName,
            final String groupName,
            final String jarRelativeIconFilename ) {
        return makeActionGroup( choices,
                                true,
                                bundleName,
                                groupName,
                                jarRelativeIconFilename );
    }

    private static XActionGroup makeActionGroup(
            final Collection< Action > actions,
            final boolean choiceGroup,
            final String bundleName,
            final String groupName,
            final String jarRelativeIconFilename ) {
        return makeActionGroup( actions,
                                choiceGroup,
                                bundleName,
                                groupName,
                                jarRelativeIconFilename,
                                false );
    }

    public static XActionGroup makeChoiceGroup(
            final Collection< Action > choices,
            final String bundleName,
            final String groupName,
            final String jarRelativeIconFilename,
            final boolean hideIfDisabled ) {
        return makeActionGroup( choices,
                                true,
                                bundleName,
                                groupName,
                                jarRelativeIconFilename,
                                hideIfDisabled );
    }

    public static XAction makeToggle( final String bundleName,
                                      final String groupName,
                                      final String itemName,
                                      final String jarRelativeIconFilename ) {
        return makeAction( ActionVerb.TOGGLE,
                           bundleName,
                           groupName,
                           itemName,
                           jarRelativeIconFilename );
    }
}