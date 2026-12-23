/*
 * MIT License
 *
 * Copyright (c) 2024, 2027 Mark Schmieder. All rights reserved.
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
package com.mhschmieder.fxcontrols.model;

import com.mhschmieder.fxgraphics.beans.BeanFactory;
import com.mhschmieder.jgraphics.image.DataSmoothing;
import com.mhschmieder.jmath.geometry.euclidean.LightSourceDirection;

import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

public class DataRenderingProperties {

    ObjectProperty< LightSourceDirection > lightSourceDirection;
    IntegerProperty shadingHeightMultiplier;
    ObjectProperty< DataSmoothing > dataSmoothing;
    DoubleProperty sampleStep;

    // NOTE: These fields have to follow JavaFX Property Beans conventions.
    private final BooleanBinding dataRenderingChanged;

    public DataRenderingProperties( final LightSourceDirection pLightSourceDirection,
                                    final int pShadingHeightMultiplier,
                                    final DataSmoothing pDataSmoothing ) {
        lightSourceDirection
                = new SimpleObjectProperty<>( pLightSourceDirection );
        shadingHeightMultiplier = new SimpleIntegerProperty(
                pShadingHeightMultiplier );
        dataSmoothing = new SimpleObjectProperty<>( pDataSmoothing );
        sampleStep = new SimpleDoubleProperty( 0.6d );

        // Bind all of the properties to the associated dirty flag.
        // NOTE: This is done during initialization, as it is best to make
        //  singleton objects and just update their values vs. reconstructing.
        dataRenderingChanged = BeanFactory.makeBooleanBinding(
                lightSourceDirectionProperty(),
                shadingHeightMultiplierProperty(),
                dataSmoothingProperty(),
                sampleStepProperty() );
    }

    public ObjectProperty< LightSourceDirection > lightSourceDirectionProperty() {
        return lightSourceDirection;
    }

    public IntegerProperty shadingHeightMultiplierProperty() {
        return shadingHeightMultiplier;
    }

    public ObjectProperty< DataSmoothing > dataSmoothingProperty() {
        return dataSmoothing;
    }

    public DoubleProperty sampleStepProperty() {
        return sampleStep;
    }

    public LightSourceDirection getLightSourceDirection() {
        return lightSourceDirection.get();
    }

    public void setLightSourceDirection( final LightSourceDirection pLightSourceDirection ) {
        lightSourceDirection.set( pLightSourceDirection );
    }

    public int getShadingHeightMultiplier() {
        return shadingHeightMultiplier.get();
    }

    public void setShadingHeightMultiplier( final int pShadingHeightMultiplier ) {
        shadingHeightMultiplier.set( pShadingHeightMultiplier );
    }

    public DataSmoothing getDataSmoothing() {
        return dataSmoothing.get();
    }

    public void setDataSmoothing( final DataSmoothing pDataSmoothing ) {
        dataSmoothing.set( pDataSmoothing );
    }

    public Double getSampleStep() {
        return sampleStep.get();
    }

    public void setSampleStep( final double pSampleStep ) {
        sampleStep.set( pSampleStep );
    }

    public BooleanBinding dataRenderingChangedProperty() {
        return dataRenderingChanged;
    }

    public boolean isDataRenderingChanged() {
        return dataRenderingChanged.get();
    }
}
