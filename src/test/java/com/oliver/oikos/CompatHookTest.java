package com.oliver.oikos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompatHookTest {
    @Test void onlyUseTheTestedCollisionSweeper() {
        assertTrue(OikosMixinPlugin.supportsSweeper("0.26.6+mc26.3"));
        assertFalse(OikosMixinPlugin.supportsSweeper(null));
        assertFalse(OikosMixinPlugin.supportsSweeper("0.11.4"));
        assertFalse(OikosMixinPlugin.supportsSweeper("0.26.6+mc26.3-experimental"));
    }
}
