/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package lineageos.preference.extra;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;

import lineageos.providers.LineageSettings;

public class LineagePartsLineageSecureSettingPrimarySwitchPreference
        extends LineagePartsPrimarySwitchPreference {

    public LineagePartsLineageSecureSettingPrimarySwitchPreference(Context context,
            AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    public LineagePartsLineageSecureSettingPrimarySwitchPreference(Context context,
            AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public LineagePartsLineageSecureSettingPrimarySwitchPreference(Context context,
            AttributeSet attrs) {
        super(context, attrs);
    }

    public LineagePartsLineageSecureSettingPrimarySwitchPreference(Context context) {
        super(context);
    }

    @Override
    protected Uri getSettingUri(String key) {
        return key != null ? LineageSettings.Secure.getUriFor(key) : null;
    }

    @Override
    protected boolean getSettingBoolean(String key, boolean defaultValue) {
        return LineageSettings.Secure.getInt(getContext().getContentResolver(), key,
                defaultValue ? 1 : 0) != 0;
    }

    @Override
    protected void putSettingBoolean(String key, boolean value) {
        LineageSettings.Secure.putInt(getContext().getContentResolver(), key, value ? 1 : 0);
    }
}
