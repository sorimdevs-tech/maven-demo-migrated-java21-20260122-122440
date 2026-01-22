package org.apache.maven.project;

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

import org.sonatype.aether.RepositorySystemSession;
import org.sonatype.aether.graph.DependencyFilter;

/**
 * @author Benjamin Bentmann
 */
public class DefaultDependencyResolutionRequest
    implements DependencyResolutionRequest
{

    private MavenProject project;

    private DependencyFilter filter;

    private RepositorySystemSession session;

    public DefaultDependencyResolutionRequest()
    {
        // enables default constructor
    }

    public DefaultDependencyResolutionRequest( MavenProject project, RepositorySystemSession session )
    {
        setMavenProject( project );
        setRepositorySession( session );
    }

    public DependencyFilter getResolutionFilter()
    {
        return filter;
    }

    public MavenProject getMavenProject()
    {
        return project;
    }

    public RepositorySystemSession getRepositorySession()
    {
        return session;
    }

    public DependencyResolutionRequest setResolutionFilter( DependencyFilter filter ) {
        Objects.requireNonNull(filter, "filter cannot be null");
        this.filter = filter;
        return this;
    }

    public DependencyResolutionRequest setMavenProject( MavenProject project ) {
        Objects.requireNonNull(project, "project cannot be null");
        this.project = project;
        return this;
    }

    public DependencyResolutionRequest setRepositorySession( RepositorySystemSession repositorySession ) {
        Objects.requireNonNull(repositorySession, "repositorySession cannot be null");
        this.session = repositorySession;
        return this;
    }

}
