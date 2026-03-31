package testingexceldemo;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Datadriven3 {
	
	
	public ArrayList<String> getData(String testcaseName,String sheetName) throws IOException
	{
		//fileInputStream argument
				ArrayList<String> a=new ArrayList<String>();
				
				FileInputStream fis=new FileInputStream("D:\\CPSAT\\2024Workspace\\RestAssuredExcelDrivenTest2\\demodata2.xlsx");
				try (XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
					int sheets=workbook.getNumberOfSheets();
					for(int i=0;i<sheets;i++)
					{
						if(workbook.getSheetName(i).equalsIgnoreCase(sheetName))
								{
						XSSFSheet sheet=workbook.getSheetAt(i);
						//Identify Testcases coloum by scanning the entire 1st row
						
						 Iterator<Row>  rows= sheet.iterator();// sheet is collection of rows
						Row firstrow= rows.next();
						Iterator<Cell> ce=firstrow.cellIterator();//row is collection of cells
						int k=0;
						int coloumn = 0;
					while(ce.hasNext())
					{
						Cell value=ce.next();
						
						if(value.getStringCellValue().equalsIgnoreCase("TestCases"))
						{
							coloumn=k;
							
						}
						
						k++;
					}
					System.out.println(coloumn);
					
					////once coloumn is identified then scan entire testcase coloum to identify purcjhase testcase row
					
					while (rows.hasNext()) {

					    Row r = rows.next();



					    Cell testCell = r.getCell(coloumn);

					    if (testCell == null) continue;



					    String cellValue = "";



					    if (testCell.getCellType() == CellType.STRING) {

					        cellValue = testCell.getStringCellValue();

					    } else {

					        cellValue = NumberToTextConverter.toText(testCell.getNumericCellValue());

					    }



					    if (cellValue.equalsIgnoreCase(testcaseName)) {



					        Iterator<Cell> cv = r.cellIterator();



					        while (cv.hasNext()) {

					            Cell c = cv.next();



					            if (c.getCellType() == CellType.STRING) {

					                a.add(c.getStringCellValue());

					            } else {

					                a.add(NumberToTextConverter.toText(c.getNumericCellValue()));

					            }

					        }

					    }

					}
					
								
					
					/*while(rows.hasNext())
					{
						
						Row r=rows.next();
						
						if(r.getCell(coloumn).getStringCellValue().equalsIgnoreCase(testcaseName))
						{
							
							////after you grab purchase testcase row = pull all the data of that row and feed into test
							
							Iterator<Cell>  cv=r.cellIterator();
							while(cv.hasNext())
							{
							Cell c=	cv.next();
							if(c.getCellTypeEnum()==CellType.STRING)
							{
								
							a.add(c.getStringCellValue());
							}
							else{
								
								a.add(NumberToTextConverter.toText(c.getNumericCellValue()));
							
							}
							}
						}
						
					
					}*/

						}
					}
				}
				
				return a;
				
	}

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
	}


}
