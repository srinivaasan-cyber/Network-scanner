package niran.wifitools;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Database Name and Version
    private static final String DATABASE_NAME = "DeviceScanner.db";
    private static final int DATABASE_VERSION = 1;

    // Table Name and Column Names
    private static final String TABLE_DEVICES = "devices";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_DEVICE_NAME = "device_name";
    private static final String COLUMN_IP_ADDRESS = "ip_address";
    private static final String COLUMN_MAC_ADDRESS = "mac_address";
    private static final String COLUMN_VENDOR_NAME = "vendor_name";

    // SQL Query to Create the Devices Table
    private static final String CREATE_TABLE_DEVICES =
            "CREATE TABLE " + TABLE_DEVICES + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_DEVICE_NAME + " TEXT, " +
                    COLUMN_IP_ADDRESS + " TEXT, " +
                    COLUMN_MAC_ADDRESS + " TEXT, " +
                    COLUMN_VENDOR_NAME + " TEXT);";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create the devices table
        db.execSQL(CREATE_TABLE_DEVICES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop table if it exists, then recreate
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DEVICES);
        onCreate(db);
    }

    // Method to insert device data into the database
    public void insertDevice(String deviceName, String ipAddress, String macAddress, String vendorName) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DEVICE_NAME, deviceName);
        values.put(COLUMN_IP_ADDRESS, ipAddress);
        values.put(COLUMN_MAC_ADDRESS, macAddress);
        values.put(COLUMN_VENDOR_NAME, vendorName);

        db.insert(TABLE_DEVICES, null, values);
        db.close();
    }

    // Method to retrieve all devices from the database
    public Cursor getAllDevices() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_DEVICES, null);
    }

    // Method to delete all records from the devices table
    public void deleteAllDevices() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_DEVICES, null, null);
        db.close();
    }
}
