package org.plugin;

import org.apache.maven.plugin.Mojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugin.logging.Log;

/**
 * @goal test
 * @execute goal="my:something:else:that:is:wrong"
 *
 * @author jdcasey
 */
public class TestPlugin
    implements Mojo
{

    private Log log;

    public void execute()
        throws MojoExecutionException, MojoFailureException
    {
    }

    public Log getLog()
    {
        return log;
    }

    public void setLog( Log log ) {
        Objects.requireNonNull(log, "log cannot be null");
        this.log = log;
    }

}
