package org.apache.maven.model.building;

/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import org.apache.maven.model.Profile;
import org.apache.maven.model.resolution.ModelResolver;

/**
 * A model building request that delegates all methods invocations to another request, meant for easy transformations by
 * subclassing.
 * 
 * @author Benjamin Bentmann
 */
class FilterModelBuildingRequest
    implements ModelBuildingRequest
{

    protected ModelBuildingRequest request;

    public FilterModelBuildingRequest( ModelBuildingRequest request )
    {
        this.request = request;
    }

    public File getPomFile()
    {
        return request.getPomFile();
    }

    public FilterModelBuildingRequest setPomFile( File pomFile ) {
        Objects.requireNonNull(pomFile, "pomFile cannot be null");
        request.setPomFile( pomFile );

        return this;
    }

    public ModelSource getModelSource()
    {
        return request.getModelSource();
    }

    public FilterModelBuildingRequest setModelSource( ModelSource modelSource ) {
        Objects.requireNonNull(modelSource, "modelSource cannot be null");
        request.setModelSource( modelSource );

        return this;
    }

    public int getValidationLevel()
    {
        return request.getValidationLevel();
    }

    public FilterModelBuildingRequest setValidationLevel( int validationLevel )
    {
        request.setValidationLevel( validationLevel );

        return this;
    }

    public boolean isProcessPlugins()
    {
        return request.isProcessPlugins();
    }

    public FilterModelBuildingRequest setProcessPlugins( boolean processPlugins )
    {
        request.setProcessPlugins( processPlugins );

        return this;
    }

    public boolean isTwoPhaseBuilding()
    {
        return request.isTwoPhaseBuilding();
    }

    public FilterModelBuildingRequest setTwoPhaseBuilding( boolean twoPhaseBuilding )
    {
        request.setTwoPhaseBuilding( twoPhaseBuilding );

        return this;
    }

    public boolean isLocationTracking()
    {
        return request.isLocationTracking();
    }

    public FilterModelBuildingRequest setLocationTracking( boolean locationTracking )
    {
        request.setLocationTracking( locationTracking );

        return this;
    }

    public List<Profile> getProfiles()
    {
        return request.getProfiles();
    }

    public FilterModelBuildingRequest setProfiles( List<Profile> profiles ) {
        Objects.requireNonNull(profiles, "profiles cannot be null");
        request.setProfiles( profiles );

        return this;
    }

    public List<String> getActiveProfileIds()
    {
        return request.getActiveProfileIds();
    }

    public FilterModelBuildingRequest setActiveProfileIds( List<String> activeProfileIds ) {
        Objects.requireNonNull(activeProfileIds, "activeProfileIds cannot be null");
        request.setActiveProfileIds( activeProfileIds );

        return this;
    }

    public List<String> getInactiveProfileIds()
    {
        return request.getInactiveProfileIds();
    }

    public FilterModelBuildingRequest setInactiveProfileIds( List<String> inactiveProfileIds ) {
        Objects.requireNonNull(inactiveProfileIds, "inactiveProfileIds cannot be null");
        request.setInactiveProfileIds( inactiveProfileIds );

        return this;
    }

    public Properties getSystemProperties()
    {
        return request.getSystemProperties();
    }

    public FilterModelBuildingRequest setSystemProperties( Properties systemProperties ) {
        Objects.requireNonNull(systemProperties, "systemProperties cannot be null");
        request.setSystemProperties( systemProperties );

        return this;
    }

    public Properties getUserProperties()
    {
        return request.getUserProperties();
    }

    public FilterModelBuildingRequest setUserProperties( Properties userProperties ) {
        Objects.requireNonNull(userProperties, "userProperties cannot be null");
        request.setUserProperties( userProperties );

        return this;
    }

    public Date getBuildStartTime()
    {
        return request.getBuildStartTime();
    }

    public ModelBuildingRequest setBuildStartTime( Date buildStartTime ) {
        Objects.requireNonNull(buildStartTime, "buildStartTime cannot be null");
        request.setBuildStartTime( buildStartTime );

        return this;
    }

    public ModelResolver getModelResolver()
    {
        return request.getModelResolver();
    }

    public FilterModelBuildingRequest setModelResolver( ModelResolver modelResolver ) {
        Objects.requireNonNull(modelResolver, "modelResolver cannot be null");
        request.setModelResolver( modelResolver );

        return this;
    }

    public ModelBuildingListener getModelBuildingListener()
    {
        return request.getModelBuildingListener();
    }

    public ModelBuildingRequest setModelBuildingListener( ModelBuildingListener modelBuildingListener ) {
        Objects.requireNonNull(modelBuildingListener, "modelBuildingListener cannot be null");
        request.setModelBuildingListener( modelBuildingListener );

        return this;
    }

    public ModelCache getModelCache()
    {
        return request.getModelCache();
    }

    public FilterModelBuildingRequest setModelCache( ModelCache modelCache ) {
        Objects.requireNonNull(modelCache, "modelCache cannot be null");
        request.setModelCache( modelCache );

        return this;
    }

}
