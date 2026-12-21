// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
// SPDX-License-Identifier: Apache-2.0
package com.openexchange.core.bridge;

import org.junit.Test;

import java.util.Map;

import static org.junit.Assert.assertEquals;

public class BridgeInterfacesTest {

    @Test
    public void providesTheClientToolsCommandLine() {
        assertEquals(Map.of("bridge-cli", BridgeInterfaces.BRIDGE_CLI), BridgeInterfaces.provides());
    }
}
