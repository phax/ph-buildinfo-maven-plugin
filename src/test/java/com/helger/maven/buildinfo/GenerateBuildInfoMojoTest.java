/*
 * Copyright (C) 2014-2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.helger.maven.buildinfo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.fail;

import java.time.Instant;

import org.apache.maven.plugin.MojoExecutionException;
import org.junit.Test;

/**
 * Test class for class {@link GenerateBuildInfoMojo}.
 *
 * @author Philip Helger
 */
public final class GenerateBuildInfoMojoTest
{
  private static void _assertInvalid (final String sValue)
  {
    try
    {
      GenerateBuildInfoMojo.parseOutputTimestamp (sValue);
      fail ("Value '" + sValue + "' should be invalid");
    }
    catch (final MojoExecutionException ex)
    {
      // expected
    }
  }

  @Test
  public void testParseOutputTimestampDisabled () throws MojoExecutionException
  {
    assertNull (GenerateBuildInfoMojo.parseOutputTimestamp (null));
    assertNull (GenerateBuildInfoMojo.parseOutputTimestamp (""));
    assertNull (GenerateBuildInfoMojo.parseOutputTimestamp ("-"));
    assertNull (GenerateBuildInfoMojo.parseOutputTimestamp ("a"));
  }

  @Test
  public void testParseOutputTimestampEpochSeconds () throws MojoExecutionException
  {
    assertEquals (Instant.ofEpochSecond (1), GenerateBuildInfoMojo.parseOutputTimestamp ("1"));
    assertEquals (Instant.ofEpochSecond (1794576177L), GenerateBuildInfoMojo.parseOutputTimestamp ("1794576177"));
  }

  @Test
  public void testParseOutputTimestampIso () throws MojoExecutionException
  {
    final Instant aExpected = Instant.parse ("2026-11-13T13:22:57Z");
    assertEquals (aExpected, GenerateBuildInfoMojo.parseOutputTimestamp ("2026-11-13T13:22:57Z"));
    assertEquals (aExpected, GenerateBuildInfoMojo.parseOutputTimestamp ("2026-11-13T14:22:57+01:00"));
    // Truncated to seconds
    assertEquals (aExpected, GenerateBuildInfoMojo.parseOutputTimestamp ("2026-11-13T13:22:57.987Z"));
  }

  @Test
  public void testParseOutputTimestampInvalid ()
  {
    _assertInvalid ("ab");
    _assertInvalid ("2026-11-13");
    _assertInvalid ("2026-11-13T13:22:57");
    _assertInvalid ("99999999999999999999");
  }
}
