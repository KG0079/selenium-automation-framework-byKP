package utils;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

public class CsvReader {

	public static Object[][] getLoginData() throws IOException {

		String path = "src/test/resources/testdata/login-data.csv";

		List<Object[]> data = new ArrayList<>();

		FileReader reader = new FileReader(path);

		Iterable<CSVRecord> records = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).build()
				.parse(reader);

		for (CSVRecord record : records) {

			data.add(new Object[] { record.get("username"), record.get("password"), record.get("expectedResult") });

		}

		reader.close();
		return data.toArray(new Object[0][]);

	}
}
