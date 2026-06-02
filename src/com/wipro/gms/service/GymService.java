package com.wipro.gms.service;
import java.util.*;
import com.wipro.gms.entity.*;
import com.wipro.gms.util.*;

public class GymService {
	private ArrayList<Member> members;
	private ArrayList<Trainer> trainers;
	private ArrayList<SessionBooking> sessions;

	public GymService(ArrayList<Member> members, ArrayList<Trainer> trainers,ArrayList<SessionBooking> sessions){
		this.members = members;
		this.trainers = trainers;
		this.sessions = sessions;
	}

	public boolean checkMember(String memberId) throws InvalidMemberException{
		for(Member m:members) {
			if(m.getMemberId().equals(memberId)){
				return true;
			}
		}
		throw new InvalidMemberException();
	}

	public boolean checkTrainers(String trainerId) throws TrainerNotAvailableException{
		for(Trainer t:trainers) {
			if(t.getTrainerId().equals(trainerId)){
				if(t.getCurrentClients()<t.getMaxClientsPerSession())
					return true;
			}
		}
		throw new TrainerNotAvailableException();
	}
	
	public SessionBooking bookSession(String memberId,String trainerId,String date,String time) throws Exception{
		checkMember(memberId);
		checkTrainers(trainerId);

		Member member=null;
		Trainer trainer=null;

		for(Member m:members){
			if(m.getMemberId().equals(memberId)) 
				member=m;
		}

		for(Trainer t:trainers){
			if(t.getTrainerId().equals(trainerId))
				trainer=t;
		}
		
		if(member.getRemainingSessions()<=0) 
			throw new SessionException();
		
		String bookingId="B"+(sessions.size()+1);
		SessionBooking sb=new SessionBooking(bookingId,memberId,trainerId,date,time);
		sessions.add(sb);
		trainer.setCurrentClients(trainer.getCurrentClients()+1);
		member.setRemainingSessions(member.getRemainingSessions()-1);
		return sb;
	}
	
	public boolean cancelSession(String bookingId) throws SessionException{
	    for(SessionBooking sb:sessions){
	        if(sb.getBookingId().equals(bookingId)){
	            sessions.remove(sb);
	            return true;
	        }
	    }
	    throw new SessionException();
	}
	
	public void printMemberSessions(String memberId){
	    for(SessionBooking sb:sessions){
	        if(sb.getMemberId().equals(memberId))
	            System.out.println(sb.getBookingId()+" "+sb.getSessionDate()+" "+sb.getSessionTime());
	    }
	}
}