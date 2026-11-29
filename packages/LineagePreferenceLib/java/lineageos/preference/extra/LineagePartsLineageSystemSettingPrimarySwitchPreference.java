/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package lineageos.preference.extra;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;

import lineageos.providers.LineageSettings;

public class LineagePartsLineageSystemSettingPrimarySwitchPreference
        extends LineagePartsPrimarySwitchPreference {

    public LineagePartsLineageSystemSettingPrimarySwitchPreference(Context context,
            AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    public LineagePartsLineageSystemSettingPrimarySwitchPreference(Context context,
            AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public LineagePartsLineageSystemSettingPrimarySwitchPreference(Context context,
            AttributeSet attrs) {
        super(context, attrs);
    }

    public LineagePartsLineageSystemSettingPrimarySwitchPreference(Context context) {
        super(context);
    }

    @Override
    protected Uri getSettingUri(String key) {
        return key != null ? LineageSettings.System.getUriFor(key) : null;
    }

    @Override
    protected boolean getSettingBoolean(String key, boolean defaultValue) {
        return LineageSettings.System.getInt(getContext().getContentResolver(), key,
                defaultValue ? 1 : 0) != 0;
    }

    @Override
    protected void putSettingBoolean(String key, boolean value) {
        LineageSettings.System.putInt(getContext().getContentResolver(), key, value ? 1 : 0);
    }
}
