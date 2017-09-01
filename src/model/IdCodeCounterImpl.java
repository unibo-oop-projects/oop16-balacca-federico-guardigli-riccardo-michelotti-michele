package model;



public class IdCodeCounterImpl implements IdCodeCounter {

	
	private long codeNum = 0;
	
	 private static IdCodeCounterImpl istance=null; //riferimento all' istanza

	    private IdCodeCounterImpl() {}//costruttore

	    public static IdCodeCounterImpl getIstance() {
	        synchronized (IdCodeCounterImpl.class) {
	            if(istance==null){
	                    istance = new IdCodeCounterImpl();
	            }
	        }
	        return istance;
	    }

		@Override
		public long getCode() {
			
			this.codeNum++;
			
			return this.codeNum;
			
		}
	
	    

}
